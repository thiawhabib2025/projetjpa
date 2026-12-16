package com.milia.ventevelos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "categorie", catalog = "production")
public class Categorie {

    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;

    protected Categorie() {
    }

    public Integer getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }
}
