package com.lastmile.deliverytracker.repository;

import com.lastmile.deliverytracker.entity.CodRate;
import com.lastmile.deliverytracker.enums.OrderType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CodRateRepository extends JpaRepository<CodRate, Long> {

    Optional<CodRate> findByOrderType(OrderType orderType);
}