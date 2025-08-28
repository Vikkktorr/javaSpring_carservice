package com.mpt.journal.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "works")
public class WorkModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idWork;

    @Column(nullable = false, length = 30)
    private String title;

    @Column(nullable = false)
    private double price;

    @OneToMany(mappedBy = "work", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderWorksModel> orderWorks;

    public WorkModel() {}

    public WorkModel(int idWork, String title, double price) {
        this.idWork = idWork;
        this.title = title;
        this.price = price;
    }

    public WorkModel(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public int getIdWork() {
        return idWork;
    }

    public void setIdWork(int idWork) {
        this.idWork = idWork;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<OrderWorksModel> getOrderWorks() {
        return orderWorks;
    }

    public void setOrderWorks(List<OrderWorksModel> orderWorks) {
        this.orderWorks = orderWorks;
    }
}
