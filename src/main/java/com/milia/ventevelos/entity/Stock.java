package com.milia.ventevelos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "stock", catalog = "production")
@IdClass(StockId.class)
public class Stock {

    @Id
    @Column(name = "MAGASIN_ID")
    private Integer magasinId;

    @Id
    @Column(name = "PRODUIT_ID")
    private Integer produitId;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;

    protected Stock() {
    }

    public Integer getMagasinId() {
        return magasinId;
    }

    public Integer getProduitId() {
        return produitId;
    }

    public Integer getQuantite() {
        return quantite;
    }
}
