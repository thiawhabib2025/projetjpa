package com.milia.ventevelos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "produit", catalog = "production")
public class Produit {

    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;

    @Column(name = "MARQUE_ID", nullable = false)
    private Integer marqueId;

    @Column(name = "CATEGORIE_ID", nullable = false)
    private Integer categorieId;

    @Column(name = "ANNEE_MODEL", nullable = false)
    private Short anneeModel;

    @Column(name = "PRIX_DEPART", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixDepart;

    protected Produit() {
    }

    public Integer getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public Integer getMarqueId() {
        return marqueId;
    }

    public Integer getCategorieId() {
        return categorieId;
    }

    public Short getAnneeModel() {
        return anneeModel;
    }

    public BigDecimal getPrixDepart() {
        return prixDepart;
    }
}
