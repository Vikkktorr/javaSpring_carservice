package com.mpt.journal.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "specializations_of_mechanics")
public class SpecializationsOfMechanicsModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idSpecialization;

    @Column(nullable = false, unique = true, length = 20)
    private String title;

    @OneToMany(mappedBy = "specialization", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MechanicsModel> mechanics;

    public SpecializationsOfMechanicsModel() {}

    public SpecializationsOfMechanicsModel(int idSpecialization, String title) {
        this.idSpecialization = idSpecialization;
        this.title = title;
    }

    public SpecializationsOfMechanicsModel(String title) {
        this.title = title;
    }

    public int getIdSpecialization() {
        return idSpecialization;
    }

    public void setIdSpecialization(int idSpecialization) {
        this.idSpecialization = idSpecialization;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<MechanicsModel> getMechanics() {
        return mechanics;
    }

    public void setMechanics(List<MechanicsModel> mechanics) {
        this.mechanics = mechanics;
    }
}
