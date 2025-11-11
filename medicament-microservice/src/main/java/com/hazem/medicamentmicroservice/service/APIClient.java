package com.hazem.medicamentmicroservice.service;

import com.hazem.medicamentmicroservice.dto.PharmacieDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PHARMACIE-MICROSERVICE")
public interface APIClient {

    // ✅ Utiliser l'endpoint /adresse/ que nous avons créé
    @GetMapping("/api/pharmacies/adresse/{adresse}")
    PharmacieDto getPharmacie(@PathVariable("adresse") String adresse);
}