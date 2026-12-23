
package com.popflow.popflow.application.store;

import com.popflow.popflow.domain.store.entity.Store;
import com.popflow.popflow.domain.store.repository.StoreRepository;
import com.popflow.popflow.global.exception.BusinessException;
import com.popflow.popflow.global.response.ResponseCode;
import com.popflow.popflow.presentation.store.dto.StoreCreateRequestDto;
import com.popflow.popflow.presentation.store.dto.StoreListResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StoreService {

    private final StoreRepository storeRepository;

    // 팝업스토어 생성
    @Transactional
    public UUID createStore(StoreCreateRequestDto request) {

        Store store = Store.builder()
                .name(request.name())
                .description(request.description())
                .location(request.location())
                .startDate(request.startDate())
                .endDate(request.endDate())
                .build();

        Store savedStore = storeRepository.save(store);

        return savedStore.getStoreId();
    }

    // 예외 처리
    public Store findStore(UUID storeId) {
        return storeRepository.findById(storeId)
                .orElseThrow(() ->
                        new BusinessException(ResponseCode.STORE_NOT_FOUND)
                );
    }

    // 전체 조회
    @Transactional(readOnly = true)
    public List<StoreListResponseDto> findAllStores() {
        return storeRepository.findAll()
                .stream()
                .map(StoreListResponseDto::from)
                .toList();
    }
}