//package com.mpt.journal.model;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "roles")
//public class RolesModel {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private int idRole;
//
//    @Column(nullable = false, unique = true, length = 20)
//    private String title;
//
//    public RolesModel() {
//    }
//
//    public RolesModel(int idRole, String title) {
//        this.idRole = idRole;
//        this.title = title;
//    }
//
//    public RolesModel(String title) {
//        this.title = title;
//    }
//
//    public int getIdRole() {
//        return idRole;
//    }
//
//    public void setIdRole(int idRole) {
//        this.idRole = idRole;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
//}
