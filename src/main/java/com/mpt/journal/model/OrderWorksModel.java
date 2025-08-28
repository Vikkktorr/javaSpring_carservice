package com.mpt.journal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "order_works")
public class OrderWorksModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idWorksInOrder;

    @Column(nullable = false)
    private int orderId;

    @Column(nullable = false)
    private int workId;

    @ManyToOne
    @JoinColumn(name = "orderId", insertable = false, updatable = false)
    private OrdersModel order;

    @ManyToOne
    @JoinColumn(name = "workId", insertable = false, updatable = false)
    private WorkModel work;


    public OrderWorksModel() {
    }

    public OrderWorksModel(int orderId, int workId) {
        this.orderId = orderId;
        this.workId = workId;
    }

    public int getIdWorksInOrder() {
        return idWorksInOrder;
    }

    public void setIdWorksInOrder(int idWorksInOrder) {
        this.idWorksInOrder = idWorksInOrder;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getWorkId() {
        return workId;
    }

    public void setWorkId(int workId) {
        this.workId = workId;
    }

    public OrdersModel getOrder() {
        return order;
    }

    public void setOrder(OrdersModel order) {
        this.order = order;
    }

    public WorkModel getWork() {
        return work;
    }

    public void setWork(WorkModel work) {
        this.work = work;
    }
}
