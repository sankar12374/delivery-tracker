package com.lastmile.deliverytracker.repository;

import com.lastmile.deliverytracker.entity.Agent;
import com.lastmile.deliverytracker.enums.AvailabilityStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgentRepository extends JpaRepository<Agent, Long> {

    List<Agent> findByAvailabilityStatus(
            AvailabilityStatus availabilityStatus
    );

    List<Agent> findByZoneIdAndAvailabilityStatus(
            Long zoneId,
            AvailabilityStatus availabilityStatus
    );
}