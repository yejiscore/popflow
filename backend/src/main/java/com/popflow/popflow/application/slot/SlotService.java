package com.popflow.popflow.application.slot;

import com.popflow.popflow.domain.slot.entity.Slot;
import com.popflow.popflow.domain.slot.repository.SlotRepository;
import com.popflow.popflow.domain.store.entity.Store;
import com.popflow.popflow.domain.store.repository.StoreRepository;
import com.popflow.popflow.global.exception.BusinessException;
import com.popflow.popflow.global.response.ResponseCode;
import com.popflow.popflow.presentation.slot.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SlotService {

    private final SlotRepository slotRepository;
    private final StoreRepository storeRepository;

    // 생성
    @Transactional
    public SlotCreateResponseDto createSlot(
            UUID storeId,
            SlotCreateRequestDto request
    ) {
        Store store = storeRepository.findByStoreIdAndIsDeletedFalse(storeId)
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.STORE_NOT_FOUND)
                );

        if (!request.endTime().isAfter(request.startTime())) {
            throw new BusinessException(ResponseCode.INVALID_SLOT_TIME);
        }

        Slot slot = Slot.builder()
                .store(store)
                .startTime(request.startTime())
                .endTime(request.endTime())
                .capacity(request.capacity())
                .build();

        Slot savedSlot = slotRepository.save(slot);

        return SlotCreateResponseDto.from(savedSlot);
    }

    // 스토어별 전체 조회
    public List<SlotDetailResponseDto> findAllSlots(UUID storeId) {

        storeRepository.findByStoreIdAndIsDeletedFalse(storeId)
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.STORE_NOT_FOUND)
                );

        return slotRepository.findAllByStore_StoreIdAndIsDeletedFalse(storeId)
                .stream()
                .map(SlotDetailResponseDto::from)
                .toList();
    }

    // 스토어별 상세 조회
    public SlotDetailResponseDto findSlot(UUID slotId) {

        Slot slot = slotRepository.findBySlotIdAndIsDeletedFalse(slotId)
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.SLOT_NOT_FOUND)
                );

        return SlotDetailResponseDto.from(slot);
    }

    // 수정
    @Transactional
    public SlotUpdateResponseDto updateSlot(
            UUID slotId,
            SlotUpdateRequestDto request
    ) {
        Slot slot = slotRepository.findBySlotIdAndIsDeletedFalse(slotId)
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.SLOT_NOT_FOUND)
                );

        LocalDateTime newStartTime = request.startTime() != null
                ? request.startTime()
                : slot.getStartTime();

        LocalDateTime newEndTime = request.endTime() != null
                ? request.endTime()
                : slot.getEndTime();

        Integer newCapacity = request.capacity() != null
                ? request.capacity()
                : slot.getCapacity();

        if (!newEndTime.isAfter(newStartTime)) {
            throw new BusinessException(ResponseCode.INVALID_SLOT_TIME);
        }

        if (newCapacity < slot.getReservedCount()) {
            throw new BusinessException(ResponseCode.INVALID_SLOT_CAPACITY);
        }

        slot.update(
                request.startTime(),
                request.endTime(),
                request.capacity()
        );

        return SlotUpdateResponseDto.from(slot);
    }

    // 삭제
    @Transactional
    public void deleteSlot(UUID slotId) {
        Slot slot = slotRepository.findBySlotIdAndIsDeletedFalse(slotId)
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.SLOT_NOT_FOUND)
                );

        slot.delete();
    }
}