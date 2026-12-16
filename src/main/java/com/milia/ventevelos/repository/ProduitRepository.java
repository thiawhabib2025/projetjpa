package com.milia.ventevelos.repository;

import com.milia.ventevelos.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
}
