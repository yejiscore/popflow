package com.popflow.popflow.application.event;

import com.popflow.popflow.domain.event.entity.Event;
import com.popflow.popflow.domain.event.repository.EventRepository;
import com.popflow.popflow.global.enums.EventStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventFailureService {

    private final EventRepository eventRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handleFailure(UUID eventId, Exception exception) {

        Event event = eventRepository.findByEventIdForUpdate(eventId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "존재하지 않는 이벤트입니다."
                ));

        if (event.getStatus() != EventStatus.PENDING
                && event.getStatus() != EventStatus.PROCESSING) {
            return;
        }

        String errorMessage = exception.getMessage();

        if (errorMessage == null || errorMessage.isBlank()) {
            errorMessage = exception.getClass().getSimpleName();
        }

        event.fail(errorMessage);

        log.error(
                "이벤트 처리 실패 - eventId: {}, retryCount: {}",
                event.getEventId(),
                event.getRetryCount(),
                exception
        );
    }
}