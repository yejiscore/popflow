package com.popflow.popflow.domain.event.repository;

import com.popflow.popflow.domain.event.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {
}