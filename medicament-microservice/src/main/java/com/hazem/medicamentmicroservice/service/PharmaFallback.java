package com.hazem.medicamentmicroservice.service;

import com.hazem.medicamentmicroservice.dto.PharmacieDto;
import org.springframework.stereotype.Component;

@Component
public class PharmaFallback implements APIClient {

    @Override
    public PharmacieDto getPharmacie(String adresse) {
        return null;
    }
}