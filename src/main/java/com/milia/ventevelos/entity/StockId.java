package com.milia.ventevelos.entity;

import java.io.Serializable;
import java.util.Objects;

public class StockId implements Serializable {

    private Integer magasinId;
    private Integer produitId;

    public StockId() {
    }

    public StockId(Integer magasinId, Integer produitId) {
        this.magasinId = magasinId;
        this.produitId = produitId;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockId stockId)) {
            return false;
        }
        return Objects.equals(magasinId, stockId.magasinId)
                && Objects.equals(produitId, stockId.produitId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(magasinId, produitId);
    }
}
