package com.hazem.pharmaciemicroservice.service;

import com.hazem.pharmaciemicroservice.dto.PharmacieDto;

public interface PharmacieService {
    PharmacieDto getPharmacieByAddresse(String adresse);
    PharmacieDto getPharmacieById(Long id); // Ajouter cette ligne
}