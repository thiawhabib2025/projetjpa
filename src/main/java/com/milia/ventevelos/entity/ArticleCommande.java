package com.milia.ventevelos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "article_commande")
@IdClass(ArticleCommandeId.class)
public class ArticleCommande {

    @Id
    @Column(name = "NUMERO_COMMANDE")
    private Integer numeroCommande;

    @Id
    @Column(name = "LIGNE")
    private Integer ligne;

    @Column(name = "PRODUIT_ID", nullable = false)
    private Integer produitId;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;

    @Column(name = "PRIX_DEPART", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixDepart;

    @Column(name = "REMISE", nullable = false, precision = 10, scale = 2)
    private BigDecimal remise;

    protected ArticleCommande() {
    }
}
