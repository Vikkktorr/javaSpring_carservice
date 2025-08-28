package com.mpt.journal.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "cars")
public class CarsModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCar;

    @Column(nullable = false, unique = true, length = 6)
    private String stateNumber;

    @Column(nullable = false, length = 30)
    private String brand;

    @Column(nullable = false, length = 30)
    private String model;

    @Column(nullable = false, length = 4)
    private String yearOfRelease;

    @OneToMany(mappedBy = "car", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrdersModel> orders;


    // Конструкторы, геттеры и сеттеры
    public CarsModel() {}

    public CarsModel(String stateNumber, String brand, String model, String yearOfRelease) {
        this.stateNumber = stateNumber;
        this.brand = brand;
        this.model = model;
        this.yearOfRelease = yearOfRelease;
    }

    public CarsModel(int idCar, String stateNumber, String brand, String model, String yearOfRelease) {
        this.idCar = idCar;
        this.stateNumber = stateNumber;
        this.brand = brand;
        this.model = model;
        this.yearOfRelease = yearOfRelease;
    }

    public int getIdCar() {
        return idCar;
    }

    public String getStateNumber() {
        return stateNumber;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getYearOfRelease() {
        return yearOfRelease;
    }

    public void setIdCar(int idCar) {
        this.idCar = idCar;
    }

    public void setStateNumber(String stateNumber) {
        this.stateNumber = stateNumber;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setYearOfRelease(String yearOfRelease) {
        this.yearOfRelease = yearOfRelease;
    }

    public List<OrdersModel> getOrders() {
        return orders;
    }

    public void setOrders(List<OrdersModel> orders) {
        this.orders = orders;
    }
}
