package com.popflow.popflow.application.event;

import com.popflow.popflow.domain.event.entity.Event;
import com.popflow.popflow.domain.event.repository.EventRepository;
import com.popflow.popflow.domain.reservation.entity.Reservation;
import com.popflow.popflow.domain.slot.entity.Slot;
import com.popflow.popflow.domain.slot.repository.SlotRepository;
import com.popflow.popflow.global.enums.EventStatus;
import com.popflow.popflow.global.enums.ReservationStatus;
import com.popflow.popflow.global.exception.BusinessException;
import com.popflow.popflow.global.response.ResponseCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventProcessorService {

    private final EventRepository eventRepository;
    private final SlotRepository slotRepository;

    @Transactional
    public void processEvent(UUID eventId) {

        Event event = eventRepository.findByEventIdForUpdate(eventId)
                .orElseThrow(() -> new BusinessException(
                        ResponseCode.EVENT_NOT_FOUND
                ));

        if (event.getStatus() != EventStatus.PENDING) {
            return;
        }

        event.process();

        Reservation reservation = event.getReservation();

        switch (event.getEventType()) {
            case "RESERVATION_CREATED" ->
                    processReservationCreated(reservation);

            case "RESERVATION_CANCELLED" ->
                    processReservationCancelled(reservation);

            default ->
                    throw new BusinessException(
                            ResponseCode.INVALID_EVENT_TYPE
                    );
        }

        event.complete();
    }

    // 예약 생성 이벤트 처리
    private void processReservationCreated(Reservation reservation) {

        if (reservation.getStatus() != ReservationStatus.PROCESSING) {
            throw new BusinessException(
                    ResponseCode.INVALID_RESERVATION_STATUS
            );
        }

        Slot slot = slotRepository
                .findBySlotIdAndStoreIdForUpdate(
                        reservation.getSlot().getSlotId(),
                        reservation.getStore().getStoreId()
                )
                .orElseThrow(() -> new BusinessException(
                        ResponseCode.SLOT_NOT_FOUND
                ));

        // 정원 초과 시 예약 거절
        if (slot.getReservedCount() + reservation.getPersonCount()
                > slot.getCapacity()) {
            reservation.reject();
            return;
        }

        slot.reserve(reservation.getPersonCount());
        reservation.confirm();
    }

    // 예약 취소 이벤트 처리
    private void processReservationCancelled(Reservation reservation) {

        if (reservation.getStatus() != ReservationStatus.CANCEL_PROCESSING) {
            throw new BusinessException(
                    ResponseCode.INVALID_RESERVATION_STATUS
            );
        }

        Slot slot = slotRepository
                .findBySlotIdAndStoreIdForUpdate(
                        reservation.getSlot().getSlotId(),
                        reservation.getStore().getStoreId()
                )
                .orElseThrow(() -> new BusinessException(
                        ResponseCode.SLOT_NOT_FOUND
                ));

        slot.release(reservation.getPersonCount());
        reservation.completeCancel();
    }
}