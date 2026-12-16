package com.milia.ventevelos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "commande")
public class Commande {

    @Id
    @Column(name = "NUMERO")
    private Integer numero;

    @Column(name = "CLIENT_ID")
    private Integer clientId;

    @Column(name = "STATUT")
    private Byte statut;

    @Column(name = "DATE_COMMANDE")
    private LocalDate dateCommande;

    @Column(name = "DATE_LIVRAISON_VOULUE")
    private LocalDate dateLivraisonVoulue;

    @Column(name = "DATE_LIVRAISON")
    private LocalDate dateLivraison;

    @Column(name = "MAGASIN_ID")
    private Integer magasinId;

    @Column(name = "VENDEUR_ID")
    private Integer vendeurId;

    protected Commande() {
    }
}
