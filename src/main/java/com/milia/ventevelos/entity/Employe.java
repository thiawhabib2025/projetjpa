package com.milia.ventevelos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "employe")
public class Employe extends Personne {

    @Column(name = "ACTIF", nullable = false)
    private boolean actif;

    @Column(name = "MAGASIN_ID", nullable = false)
    private Integer magasinId;

    @Column(name = "MANAGER_ID")
    private Integer managerId;

    protected Employe() {
    }

    public boolean isActif() {
        return actif;
    }

    public Integer getMagasinId() {
        return magasinId;
    }

    public Integer getManagerId() {
        return managerId;
    }
}
