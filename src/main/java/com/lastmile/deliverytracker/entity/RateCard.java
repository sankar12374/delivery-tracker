package com.lastmile.deliverytracker.entity;

import com.lastmile.deliverytracker.enums.OrderType;
import jakarta.persistence.*;

@Entity
@Table(name = "rate_cards")
public class RateCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pickup_zone_id", nullable = false)
    private Zone pickupZone;

    @ManyToOne
    @JoinColumn(name = "drop_zone_id", nullable = false)
    private Zone dropZone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderType orderType;

    @Column(nullable = false)
    private Double ratePerKg;

    public RateCard() {
    }

    public RateCard(
            Zone pickupZone,
            Zone dropZone,
            OrderType orderType,
            Double ratePerKg
    ) {
        this.pickupZone = pickupZone;
        this.dropZone = dropZone;
        this.orderType = orderType;
        this.ratePerKg = ratePerKg;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Zone getPickupZone() {
        return pickupZone;
    }

    public void setPickupZone(Zone pickupZone) {
        this.pickupZone = pickupZone;
    }

    public Zone getDropZone() {
        return dropZone;
    }

    public void setDropZone(Zone dropZone) {
        this.dropZone = dropZone;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
    }

    public Double getRatePerKg() {
        return ratePerKg;
    }

    public void setRatePerKg(Double ratePerKg) {
        this.ratePerKg = ratePerKg;
    }
}