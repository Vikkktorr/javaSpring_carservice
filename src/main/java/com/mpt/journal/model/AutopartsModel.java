package com.mpt.journal.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "autoparts")
public class AutopartsModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idAutopart;

    @Column(nullable = false, length = 30)
    private String title;

    @Column(nullable = false)
    private double price;

    @OneToMany(mappedBy = "autopart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderAutopartsModel> orderAutoparts;


    public AutopartsModel() {}

    public AutopartsModel(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public AutopartsModel(int idAutopart, String title, double price) {
        this.idAutopart = idAutopart;
        this.title = title;
        this.price = price;
    }

    public int getIdAutopart() {
        return idAutopart;
    }

    public void setIdAutopart(int idAutopart) {
        this.idAutopart = idAutopart;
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

    public List<OrderAutopartsModel> getOrderAutoparts() {
        return orderAutoparts;
    }

    public void setOrderAutoparts(List<OrderAutopartsModel> orderAutoparts) {
        this.orderAutoparts = orderAutoparts;
    }
}
