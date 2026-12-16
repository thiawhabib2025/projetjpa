package com.milia.ventevelos.repository;

import com.milia.ventevelos.entity.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeRepository extends JpaRepository<Employe, Integer> {
}
