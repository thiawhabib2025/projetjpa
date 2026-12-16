package com.milia.ventevelos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class Personne {

    @Id
    @Column(name = "ID")
    protected Integer id;

    @Column(name = "PRENOM", nullable = false, length = 255)
    protected String prenom;

    @Column(name = "NOM", nullable = false, length = 255)
    protected String nom;

    @Column(name = "TELEPHONE", length = 25)
    protected String telephone;

    @Column(name = "EMAIL", nullable = false, length = 255)
    protected String email;

    protected Personne() {
    }

    public Integer getId() {
        return id;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNom() {
        return nom;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }
}
