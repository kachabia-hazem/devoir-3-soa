package com.hazem.pharmaciemicroservice.repos;

import com.hazem.pharmaciemicroservice.entities.Pharmacie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PharmacieRepository extends JpaRepository<Pharmacie, Long> {
    Pharmacie findByAdresse(String adresse);
    // La méthode findById est déjà héritée de JpaRepository
}