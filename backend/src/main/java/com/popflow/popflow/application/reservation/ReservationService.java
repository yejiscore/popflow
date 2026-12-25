package com.popflow.popflow.application.reservation;

import com.popflow.popflow.domain.event.entity.Event;
import com.popflow.popflow.domain.event.repository.EventRepository;
import com.popflow.popflow.domain.reservation.entity.Reservation;
import com.popflow.popflow.domain.reservation.repository.ReservationRepository;
import com.popflow.popflow.domain.slot.entity.Slot;
import com.popflow.popflow.domain.slot.repository.SlotRepository;
import com.popflow.popflow.domain.store.entity.Store;
import com.popflow.popflow.domain.store.repository.StoreRepository;
import com.popflow.popflow.domain.user.entity.User;
import com.popflow.popflow.domain.user.repository.UserRepository;
import com.popflow.popflow.global.exception.BusinessException;
import com.popflow.popflow.global.response.ResponseCode;
import com.popflow.popflow.presentation.reservation.dto.ReservationCreateRequestDto;
import com.popflow.popflow.presentation.reservation.dto.ReservationCreateResponseDto;
import com.popflow.popflow.presentation.reservation.dto.ReservationDetailResponseDto;
import com.popflow.popflow.global.enums.ReservationStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final StoreRepository storeRepository;
    private final SlotRepository slotRepository;

    // 예약
    @Transactional
    public ReservationCreateResponseDto createReservation(
            ReservationCreateRequestDto request
    ) {
        User user = userRepository
                .findByUserIdAndIsDeletedFalse(request.userId())
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.USER_NOT_FOUND)
                );

        Store store = storeRepository
                .findByStoreIdAndIsDeletedFalse(request.storeId())
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.STORE_NOT_FOUND)
                );

        Slot slot = slotRepository
                .findBySlotIdAndStore_StoreIdAndIsDeletedFalse(
                        request.slotId(),
                        request.storeId()
                )
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.INVALID_RESERVATION_SLOT)
                );

        Reservation reservation = new Reservation(
                user,
                store,
                slot,
                request.personCount()
        );

        Reservation savedReservation =
                reservationRepository.save(reservation);

        Event event = new Event(
                savedReservation,
                "RESERVATION_CREATED"
        );

        Event savedEvent = eventRepository.save(event);

        return ReservationCreateResponseDto.from(
                savedReservation,
                savedEvent
        );
    }

    // 상세 조회
    public ReservationDetailResponseDto findReservation(
            UUID reservationId
    ) {
        Reservation reservation = reservationRepository
                .findByReservationId(reservationId)
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.RESERVATION_NOT_FOUND)
                );

        return ReservationDetailResponseDto.from(reservation);
    }

    // 유저별 예약 목록 조회
    public List<ReservationDetailResponseDto> findAllReservations(
            UUID userId
    ) {
        userRepository.findByUserIdAndIsDeletedFalse(userId)
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.USER_NOT_FOUND)
                );

        return reservationRepository.findAllByUser_UserId(userId)
                .stream()
                .map(ReservationDetailResponseDto::from)
                .toList();
    }

    // 취소
    @Transactional
    public void cancelReservation(UUID reservationId) {
        Reservation reservation = reservationRepository
                .findByReservationId(reservationId)
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.RESERVATION_NOT_FOUND)
                );

        if (reservation.getStatus() != ReservationStatus.CONFIRMED) {
            throw new BusinessException(
                    ResponseCode.INVALID_RESERVATION_STATUS
            );
        }

        reservation.requestCancel();

        Event event = new Event(
                reservation,
                "RESERVATION_CANCELLED"
        );

        eventRepository.save(event);
    }
}