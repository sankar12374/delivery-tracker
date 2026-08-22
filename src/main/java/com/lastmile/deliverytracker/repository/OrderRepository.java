package com.lastmile.deliverytracker.repository;

import com.lastmile.deliverytracker.entity.Order;
import com.lastmile.deliverytracker.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByCustomerId(Long customerId);

    List<Order> findByAgentId(Long agentId);

    List<Order> findByStatus(OrderStatus status);

    List<Order> findByPickupZoneId(Long zoneId);

    List<Order> findByDropZoneId(Long zoneId);
}