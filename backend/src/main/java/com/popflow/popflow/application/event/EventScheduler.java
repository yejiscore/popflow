package com.popflow.popflow.application.event;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EventScheduler {

    private final EventService eventService;

    // 3초마다 대기 이벤트 확인
    @Scheduled(fixedDelay = 3000)
    public void processEvents() {
        eventService.processPendingEvents();
    }
}