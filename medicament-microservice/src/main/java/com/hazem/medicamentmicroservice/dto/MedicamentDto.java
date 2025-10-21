package com.hazem.medicamentmicroservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicamentDto {
    private long id;
    private String name;
    private String description;
    private String adresse;
    private String PharmaName;

}
