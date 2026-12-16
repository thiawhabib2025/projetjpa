package com.milia.ventevelos.repository;

import com.milia.ventevelos.entity.Stock;
import com.milia.ventevelos.entity.StockId;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface StockRepository extends JpaRepository<Stock, StockId> {

    @Query(value = """
            SELECT p.ID AS productId,
                   p.NOM AS productName,
                   COALESCE(SUM(s.QUANTITE), 0) AS quantity
            FROM production.produit p
            LEFT JOIN production.stock s ON s.PRODUIT_ID = p.ID
            GROUP BY p.ID, p.NOM
            ORDER BY p.NOM
            """, nativeQuery = true)
    List<StockProduitView> findStockTotalParProduit();

    interface StockProduitView {
        Integer getProductId();

        String getProductName();

        BigDecimal getQuantity();
    }
}
