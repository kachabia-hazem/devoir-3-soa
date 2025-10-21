package com.hazem.medicamentmicroservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class APIResponseDto {
    private MedicamentDto medicament;
    private PharmacieDto pharmacie;
}
