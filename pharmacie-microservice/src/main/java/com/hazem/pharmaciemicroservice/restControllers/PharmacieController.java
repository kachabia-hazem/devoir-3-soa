package com.hazem.pharmaciemicroservice.restControllers;

import com.hazem.pharmaciemicroservice.dto.PharmacieDto;
import com.hazem.pharmaciemicroservice.service.PharmacieService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pharmacies")
public class PharmacieController {

    private PharmacieService pharmacieService;

    public PharmacieController(PharmacieService pharmacieService) {
        this.pharmacieService = pharmacieService;
    }

    // IMPORTANT : Mettre la route spécifique AVANT la route générique
    // Recherche par adresse (pour /api/pharmacies/adresse/algerie)
    @GetMapping("/adresse/{adresse}")
    public ResponseEntity<PharmacieDto> getPharmacieByAdresse(@PathVariable("adresse") String adresse) {
        try {
            PharmacieDto pharmacieDto = pharmacieService.getPharmacieByAddresse(adresse);
            return new ResponseEntity<>(pharmacieDto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    // Recherche par ID (pour /api/pharmacies/1)
    @GetMapping("/{id}")
    public ResponseEntity<PharmacieDto> getPharmacieById(@PathVariable("id") Long id) {
        try {
            PharmacieDto pharmacieDto = pharmacieService.getPharmacieById(id);
            return new ResponseEntity<>(pharmacieDto, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
}
