package com.hazem.medicamentmicroservice.service;

import com.hazem.medicamentmicroservice.dto.PharmacieDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "http://localhost:8050", value = "PHARMACIE")
@FeignClient(name = "PHARMACIE-MICROSERVICE")

public interface APIClient {

    @GetMapping("/api/pharmacies/{pharmacie-adresse}")
    PharmacieDto getPharmacie(@PathVariable("pharmacie-adresse") String pharmacie_adresse);
}
