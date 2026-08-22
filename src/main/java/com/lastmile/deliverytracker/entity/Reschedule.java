package com.lastmile.deliverytracker.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "reschedules")
public class Reschedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne
    @JoinColumn(name = "old_agent_id")
    private Agent oldAgent;

    @ManyToOne
    @JoinColumn(name = "new_agent_id")
    private Agent newAgent;

    @Column(nullable = false)
    private LocalDate newDeliveryDate;

    private String reason;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public Reschedule() {
    }

    public Reschedule(
            Order order,
            Agent oldAgent,
            Agent newAgent,
            LocalDate newDeliveryDate,
            String reason,
            LocalDateTime createdAt
    ) {
        this.order = order;
        this.oldAgent = oldAgent;
        this.newAgent = newAgent;
        this.newDeliveryDate = newDeliveryDate;
        this.reason = reason;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Agent getOldAgent() {
        return oldAgent;
    }

    public void setOldAgent(Agent oldAgent) {
        this.oldAgent = oldAgent;
    }

    public Agent getNewAgent() {
        return newAgent;
    }

    public void setNewAgent(Agent newAgent) {
        this.newAgent = newAgent;
    }

    public LocalDate getNewDeliveryDate() {
        return newDeliveryDate;
    }

    public void setNewDeliveryDate(LocalDate newDeliveryDate) {
        this.newDeliveryDate = newDeliveryDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}