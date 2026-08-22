package com.lastmile.deliverytracker.dto;

import com.lastmile.deliverytracker.enums.OrderType;
import com.lastmile.deliverytracker.enums.PaymentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateOrderRequest {

    @NotBlank
    private String pickupAddress;

    @NotNull
    private Long pickupZoneId;

    @NotBlank
    private String dropAddress;

    @NotNull
    private Long dropZoneId;

    @NotNull
    @Positive
    private Double length;

    @NotNull
    @Positive
    private Double breadth;

    @NotNull
    @Positive
    private Double height;

    @NotNull
    @Positive
    private Double actualWeight;

    @NotNull
    private OrderType orderType;

    @NotNull
    private PaymentType paymentType;

    public CreateOrderRequest() {
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public Long getPickupZoneId() {
        return pickupZoneId;
    }

    public void setPickupZoneId(Long pickupZoneId) {
        this.pickupZoneId = pickupZoneId;
    }

    public String getDropAddress() {
        return dropAddress;
    }

    public void setDropAddress(String dropAddress) {
        this.dropAddress = dropAddress;
    }

    public Long getDropZoneId() {
        return dropZoneId;
    }

    public void setDropZoneId(Long dropZoneId) {
        this.dropZoneId = dropZoneId;
    }

    public Double getLength() {
        return length;
    }

    public void setLength(Double length) {
        this.length = length;
    }

    public Double getBreadth() {
        return breadth;
    }

    public void setBreadth(Double breadth) {
        this.breadth = breadth;
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    public Double getActualWeight() {
        return actualWeight;
    }

    public void setActualWeight(Double actualWeight) {
        this.actualWeight = actualWeight;
    }

    public OrderType getOrderType() {
        return orderType;
    }

    public void setOrderType(OrderType orderType) {
        this.orderType = orderType;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }
}