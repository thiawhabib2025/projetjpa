package com.milia.ventevelos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "marque", catalog = "production")
public class Marque {

    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;

    protected Marque() {
    }

    public Integer getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }
}
