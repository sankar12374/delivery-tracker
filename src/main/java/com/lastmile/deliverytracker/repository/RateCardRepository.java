package com.lastmile.deliverytracker.repository;

import com.lastmile.deliverytracker.entity.RateCard;
import com.lastmile.deliverytracker.enums.OrderType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RateCardRepository extends JpaRepository<RateCard, Long> {

    Optional<RateCard> findByPickupZoneIdAndDropZoneIdAndOrderType(
            Long pickupZoneId,
            Long dropZoneId,
            OrderType orderType
    );
}