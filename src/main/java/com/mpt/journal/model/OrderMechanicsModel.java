package com.mpt.journal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "order_mechanics")
public class OrderMechanicsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idOrderMechanics;

    @Column(nullable = false)
    private int orderId;

    @Column(nullable = false)
    private int mechanicId;

    @ManyToOne
    @JoinColumn(name = "orderId", insertable = false, updatable = false)
    private OrdersModel order;

    @ManyToOne
    @JoinColumn(name = "mechanicId", insertable = false, updatable = false)
    private MechanicsModel mechanic;


    public OrderMechanicsModel() {
    }

    public OrderMechanicsModel(int orderId, int mechanicId) {
        this.orderId = orderId;
        this.mechanicId = mechanicId;
    }

    public int getIdOrderMechanics() {
        return idOrderMechanics;
    }

    public void setIdOrderMechanics(int idOrderMechanics) {
        this.idOrderMechanics = idOrderMechanics;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getMechanicId() {
        return mechanicId;
    }

    public void setMechanicId(int mechanicId) {
        this.mechanicId = mechanicId;
    }

    public OrdersModel getOrder() {
        return order;
    }

    public void setOrder(OrdersModel order) {
        this.order = order;
    }

    public MechanicsModel getMechanic() {
        return mechanic;
    }

    public void setMechanic(MechanicsModel mechanic) {
        this.mechanic = mechanic;
    }
}
