package com.lastmile.deliverytracker.entity;

import com.lastmile.deliverytracker.enums.OrderType;
import jakarta.persistence.*;

@Entity
@Table(name = "cod_rates")
public class CodRate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private OrderType orderType;

    @Column(nullable = false)
    private Double surcharge;

    public CodRate() {
    }

    public CodRate(OrderType orderType, Double surcharge) {
        this.orderType = orderType;
        this.surcharge = surcharge;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
    }

    public Double getSurcharge() {
        return surcharge;
    }

    public void setSurcharge(Double surcharge) {
        this.surcharge = surcharge;
    }
}