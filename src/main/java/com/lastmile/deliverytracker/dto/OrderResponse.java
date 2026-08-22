package com.lastmile.deliverytracker.dto;

import com.lastmile.deliverytracker.enums.OrderStatus;
import com.lastmile.deliverytracker.enums.OrderType;
import com.lastmile.deliverytracker.enums.PaymentType;

public class OrderResponse {

    private Long orderId;
    private String pickupAddress;
    private String dropAddress;

    private Double actualWeight;
    private Double volumetricWeight;
    private Double billableWeight;

    private OrderType orderType;
    private PaymentType paymentType;

    private Double deliveryCharge;
    private Double codSurcharge;
    private Double totalCharge;

    private OrderStatus status;

    public OrderResponse(
            Long orderId,
            String pickupAddress,
            String dropAddress,
            Double actualWeight,
            Double volumetricWeight,
            Double billableWeight,
            OrderType orderType,
            PaymentType paymentType,
            Double deliveryCharge,
            Double codSurcharge,
            Double totalCharge,
            OrderStatus status
    ) {
        this.orderId = orderId;
        this.pickupAddress = pickupAddress;
        this.dropAddress = dropAddress;
        this.actualWeight = actualWeight;
        this.volumetricWeight = volumetricWeight;
        this.billableWeight = billableWeight;
        this.orderType = orderType;
        this.paymentType = paymentType;
        this.deliveryCharge = deliveryCharge;
        this.codSurcharge = codSurcharge;
        this.totalCharge = totalCharge;
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public String getDropAddress() {
        return dropAddress;
    }

    public Double getActualWeight() {
        return actualWeight;
    }

    public Double getVolumetricWeight() {
        return volumetricWeight;
    }

    public Double getBillableWeight() {
        return billableWeight;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public Double getDeliveryCharge() {
        return deliveryCharge;
    }

    public Double getCodSurcharge() {
        return codSurcharge;
    }

    public Double getTotalCharge() {
        return totalCharge;
    }

    public OrderStatus getStatus() {
        return status;
    }
}