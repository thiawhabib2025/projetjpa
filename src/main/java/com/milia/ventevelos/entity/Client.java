package com.milia.ventevelos.entity;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "client")
public class Client extends Personne {

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "ville", column = @Column(name = "VILLE", length = 50))
    })
    private Adresse adresse;

    protected Client() {
    }

    public Adresse getAdresse() {
        return adresse;
    }
}
