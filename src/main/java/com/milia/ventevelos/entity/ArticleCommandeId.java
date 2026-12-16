package com.milia.ventevelos.entity;

import java.io.Serializable;
import java.util.Objects;

public class ArticleCommandeId implements Serializable {

    private Integer numeroCommande;
    private Integer ligne;

    public ArticleCommandeId() {
    }

    public ArticleCommandeId(Integer numeroCommande, Integer ligne) {
        this.numeroCommande = numeroCommande;
        this.ligne = ligne;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArticleCommandeId articleId)) {
            return false;
        }
        return Objects.equals(numeroCommande, articleId.numeroCommande)
                && Objects.equals(ligne, articleId.ligne);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroCommande, ligne);
    }
}
