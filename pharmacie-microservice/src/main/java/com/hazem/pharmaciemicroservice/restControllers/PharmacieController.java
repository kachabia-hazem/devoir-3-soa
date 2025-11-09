package com.hazem.pharmaciemicroservice.restControllers;

import com.hazem.pharmaciemicroservice.config.Configuration;
import com.hazem.pharmaciemicroservice.dto.PharmacieDto;
import com.hazem.pharmaciemicroservice.service.PharmacieService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pharmacies")


public class PharmacieController {
    private PharmacieService pharmacieService;

    @Value("${build.version}")
    private String buildVersion;

    @Autowired
    Configuration configuration;

    public PharmacieController(PharmacieService pharmacieService) {
        this.pharmacieService = pharmacieService;
    }

    @GetMapping("{adresse}")
    public ResponseEntity<PharmacieDto> getPharmacieByAddresse(@PathVariable("adresse") String adresse)
    {
        return new ResponseEntity<PharmacieDto>(
                pharmacieService.getPharmacieByAddresse(adresse), HttpStatus.OK);
    }


    @GetMapping("/version")
    public ResponseEntity<String> version()
    {
        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
    }


    @GetMapping("/author")
    public ResponseEntity<String> retrieveAuthorInfo() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(configuration.getName()+" "+configuration.getEmail() );
    }










}
