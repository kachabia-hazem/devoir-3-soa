package com.hazem.medicamentmicroservice.repos;

import com.hazem.medicamentmicroservice.entities.Medicament;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicamentRepository extends JpaRepository<Medicament, Long> {

}
