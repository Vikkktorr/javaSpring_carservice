package com.mpt.journal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "order_autoparts")
public class OrderAutopartsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPartsInOrder;

    @Column(nullable = false)
    private int orderId;

    @Column(nullable = false)
    private int autopartId;

    @ManyToOne
    @JoinColumn(name = "orderId", insertable = false, updatable = false)
    private OrdersModel order;

    @ManyToOne
    @JoinColumn(name = "autopartId", insertable = false, updatable = false)
    private AutopartsModel autopart;

    public OrderAutopartsModel() {
    }

    public OrderAutopartsModel(int orderId, int autopartId) {
        this.orderId = orderId;
        this.autopartId = autopartId;
    }

    public int getIdPartsInOrder() {
        return idPartsInOrder;
    }

    public void setIdPartsInOrder(int idPartsInOrder) {
        this.idPartsInOrder = idPartsInOrder;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getAutopartId() {
        return autopartId;
    }

    public void setAutopartId(int autopartId) {
        this.autopartId = autopartId;
    }

    public OrdersModel getOrder() {
        return order;
    }

    public void setOrder(OrdersModel order) {
        this.order = order;
    }

    public AutopartsModel getAutopart() {
        return autopart;
    }

    public void setAutopart(AutopartsModel autopart) {
        this.autopart = autopart;
    }
}
