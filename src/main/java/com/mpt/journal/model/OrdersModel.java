package com.mpt.journal.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "orders")
public class OrdersModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idOrder;

    @Column( nullable = false)
    private LocalDate dateOfAcceptance;

    @Column
    private LocalDate dateOfCompletion;

    @Column(precision = 8, scale = 2)
    private BigDecimal totalCost;

    @Column(nullable = false)
    private int carId;

    @Column(nullable = false)
    private int userId;

    @ManyToOne
    @JoinColumn(name = "carId", insertable = false, updatable = false)
    private CarsModel car;

    @ManyToOne
    @JoinColumn(name = "userId", insertable = false, updatable = false)
    private UsersModel user;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderAutopartsModel> orderAutoparts;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderWorksModel> orderWorks;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderMechanicsModel> orderMechanics;

    // Конструкторы
    public OrdersModel() {}

    public OrdersModel(LocalDate dateOfAcceptance, LocalDate dateOfCompletion,
                       BigDecimal totalCost, int carId, int userId) {
        this.dateOfAcceptance = dateOfAcceptance;
        this.dateOfCompletion = dateOfCompletion;
        this.totalCost = totalCost;
        this.carId = carId;
        this.userId = userId;
    }

    // Геттеры и сеттеры
    public int getIdOrder() {
        return idOrder;
    }

    public LocalDate getDateOfAcceptance() {
        return dateOfAcceptance;
    }

    public LocalDate getDateOfCompletion() {
        return dateOfCompletion;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public int getCarId() {
        return carId;
    }

    public int getUserId() {
        return userId;
    }

    public void setIdOrder(int idOrder) {
        this.idOrder = idOrder;
    }

    public void setDateOfAcceptance(LocalDate dateOfAcceptance) {
        this.dateOfAcceptance = dateOfAcceptance;
    }

    public void setDateOfCompletion(LocalDate dateOfCompletion) {
        this.dateOfCompletion = dateOfCompletion;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public CarsModel getCar() {
        return car;
    }

    public void setCar(CarsModel car) {
        this.car = car;
    }

    public UsersModel getUser() {
        return user;
    }

    public void setUser(UsersModel user) {
        this.user = user;
    }

    public List<OrderAutopartsModel> getOrderAutoparts() {
        return orderAutoparts;
    }

    public void setOrderAutoparts(List<OrderAutopartsModel> orderAutoparts) {
        this.orderAutoparts = orderAutoparts;
    }

    public List<OrderWorksModel> getOrderWorks() {
        return orderWorks;
    }

    public void setOrderWorks(List<OrderWorksModel> orderWorks) {
        this.orderWorks = orderWorks;
    }

    public List<OrderMechanicsModel> getOrderMechanics() {
        return orderMechanics;
    }

    public void setOrderMechanics(List<OrderMechanicsModel> orderMechanics) {
        this.orderMechanics = orderMechanics;
    }
}
