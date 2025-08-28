package com.mpt.journal.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "mechanics")
public class MechanicsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMechanic;

    @Column(nullable = false, length = 30)
    private String surname;

    @Column(nullable = false, length = 30)
    private String name;

    @Column(length = 30)
    private String middleName;

    @Column(nullable = false)
    private int specializationId;

    @ManyToOne
    @JoinColumn(name = "specializationId", insertable = false, updatable = false)
    private SpecializationsOfMechanicsModel specialization;

    @OneToMany(mappedBy = "mechanic", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderMechanicsModel> orderMechanics;


    public MechanicsModel() {}

    public MechanicsModel(String surname, String name, String middleName, int specializationId) {
        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
        this.specializationId = specializationId;
    }

    // Геттеры и сеттеры
    public int getIdMechanic() {
        return idMechanic;
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public String getMiddleName() {
        return middleName;
    }

    public int getSpecializationId() {
        return specializationId;
    }

    public void setIdMechanic(int id) {
        this.idMechanic = id;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public void setSpecializationId(int specializationId) {
        this.specializationId = specializationId;
    }

    public SpecializationsOfMechanicsModel getSpecialization() {
        return specialization;
    }

    public void setSpecialization(SpecializationsOfMechanicsModel specialization) {
        this.specialization = specialization;
    }

    public List<OrderMechanicsModel> getOrderMechanics() {
        return orderMechanics;
    }

    public void setOrderMechanics(List<OrderMechanicsModel> orderMechanics) {
        this.orderMechanics = orderMechanics;
    }
}
