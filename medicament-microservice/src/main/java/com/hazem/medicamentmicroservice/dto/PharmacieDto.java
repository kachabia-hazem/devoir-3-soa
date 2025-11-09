package com.hazem.medicamentmicroservice.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class PharmacieDto {
    private Long id;
    private String PharmaName;
    private String adresse;

}
