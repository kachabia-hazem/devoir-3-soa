package com.hazem.medicamentmicroservice.restControllers;

import com.hazem.medicamentmicroservice.config.Configuration;
import com.hazem.medicamentmicroservice.dto.APIResponseDto;
import com.hazem.medicamentmicroservice.dto.MedicamentDto;
import com.hazem.medicamentmicroservice.service.MedicamentService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/medicaments")
@AllArgsConstructor
public class MedicamentController {
    private MedicamentService  medicamentService;
    @Autowired
    Configuration configuration;
    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getMedicamentById(@PathVariable long id){
        return new ResponseEntity<APIResponseDto>(
                medicamentService.getMedicamentById(id), HttpStatus.OK);
    }
    @GetMapping("/author")
    public ResponseEntity<String> retrieveAuthorInfo() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(configuration.getName()+" "+configuration.getEmail() );
    }
}
