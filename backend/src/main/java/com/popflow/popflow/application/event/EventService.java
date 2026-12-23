package com.popflow.popflow.application.event;

import com.popflow.popflow.domain.event.entity.Event;
import com.popflow.popflow.domain.event.repository.EventRepository;
import com.popflow.popflow.global.enums.EventStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final EventProcessorService eventProcessorService;
    private final EventFailureService eventFailureService;

    // 대기 중인 이벤트 처리
    public void processPendingEvents() {

        List<Event> events =
                eventRepository.findTop100ByStatusOrderByCreatedAtAsc(
                        EventStatus.PENDING
                );

        for (Event event : events) {

            UUID eventId = event.getEventId();

            try {
                eventProcessorService.processEvent(eventId);
            } catch (Exception e) {
                eventFailureService.handleFailure(eventId, e);
            }
        }
    }
}