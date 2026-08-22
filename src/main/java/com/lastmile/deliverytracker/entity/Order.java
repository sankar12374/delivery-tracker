package com.lastmile.deliverytracker.entity;

import com.lastmile.deliverytracker.enums.OrderStatus;
import com.lastmile.deliverytracker.enums.OrderType;
import com.lastmile.deliverytracker.enums.PaymentType;
import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Customer who created the order
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    // Pickup information
    @Column(nullable = false)
    private String pickupAddress;

    @ManyToOne
    @JoinColumn(name = "pickup_zone_id", nullable = false)
    private Zone pickupZone;

    // Drop information
    @Column(nullable = false)
    private String dropAddress;

    @ManyToOne
    @JoinColumn(name = "drop_zone_id", nullable = false)
    private Zone dropZone;

    // Package dimensions
    @Column(nullable = false)
    private Double length;

    @Column(nullable = false)
    private Double breadth;

    @Column(nullable = false)
    private Double height;

    // Weight calculation
    @Column(nullable = false)
    private Double actualWeight;

    @Column(nullable = false)
    private Double volumetricWeight;

    @Column(nullable = false)
    private Double billableWeight;

    // Order and payment type
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderType orderType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentType paymentType;

    // Charges
    @Column(nullable = false)
    private Double deliveryCharge;

    @Column(nullable = false)
    private Double codSurcharge;

    @Column(nullable = false)
    private Double totalCharge;

    // Assigned delivery agent
    @ManyToOne
    @JoinColumn(name = "agent_id")
    private Agent agent;

    // Current status
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    public Order() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getCustomer() {
        return customer;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public Zone getPickupZone() {
        return pickupZone;
    }

    public void setPickupZone(Zone pickupZone) {
        this.pickupZone = pickupZone;
    }

    public String getDropAddress() {
        return dropAddress;
    }

    public void setDropAddress(String dropAddress) {
        this.dropAddress = dropAddress;
    }

    public Zone getDropZone() {
        return dropZone;
    }

    public void setDropZone(Zone dropZone) {
        this.dropZone = dropZone;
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

    public Double getVolumetricWeight() {
        return volumetricWeight;
    }

    public void setVolumetricWeight(Double volumetricWeight) {
        this.volumetricWeight = volumetricWeight;
    }

    public Double getBillableWeight() {
        return billableWeight;
    }

    public void setBillableWeight(Double billableWeight) {
        this.billableWeight = billableWeight;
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

    public Double getDeliveryCharge() {
        return deliveryCharge;
    }

    public void setDeliveryCharge(Double deliveryCharge) {
        this.deliveryCharge = deliveryCharge;
    }

    public Double getCodSurcharge() {
        return codSurcharge;
    }

    public void setCodSurcharge(Double codSurcharge) {
        this.codSurcharge = codSurcharge;
    }

    public Double getTotalCharge() {
        return totalCharge;
    }

    public void setTotalCharge(Double totalCharge) {
        this.totalCharge = totalCharge;
    }

    public Agent getAgent() {
        return agent;
    }

    public void setAgent(Agent agent) {
        this.agent = agent;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}