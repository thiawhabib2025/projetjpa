package com.milia.ventevelos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Adresse {

    @Column(name = "ADRESSE", length = 255)
    private String adresse;

    @Column(name = "VILLE", length = 255)
    private String ville;

    @Column(name = "ETAT", length = 25)
    private String etat;

    @Column(name = "CODE_ZIP", length = 5)
    private String codeZip;

    protected Adresse() {
    }

    public String getAdresse() {
        return adresse;
    }

    public String getVille() {
        return ville;
    }

    public String getEtat() {
        return etat;
    }

    public String getCodeZip() {
        return codeZip;
    }
}
