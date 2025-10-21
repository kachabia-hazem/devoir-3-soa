package com.hazem.pharmaciemicroservice.restControllers;

import com.hazem.pharmaciemicroservice.dto.PharmacieDto;
import com.hazem.pharmaciemicroservice.service.PharmacieService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pharmacies")
@AllArgsConstructor

public class PharmacieController {
    private PharmacieService pharmacieService;
    @GetMapping("{adresse}")
    public ResponseEntity<PharmacieDto> getPharmacieByAddresse(@PathVariable("adresse") String adresse)
    {
        return new ResponseEntity<PharmacieDto>(
                pharmacieService.getPharmacieByAddresse(adresse), HttpStatus.OK);
    }










}
