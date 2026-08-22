package com.lastmile.deliverytracker.repository;

import com.lastmile.deliverytracker.entity.Reschedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RescheduleRepository
        extends JpaRepository<Reschedule, Long> {

    List<Reschedule> findByOrderId(Long orderId);
}