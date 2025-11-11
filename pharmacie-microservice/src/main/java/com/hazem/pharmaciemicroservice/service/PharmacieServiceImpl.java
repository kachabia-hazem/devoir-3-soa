package com.hazem.pharmaciemicroservice.service;

import com.hazem.pharmaciemicroservice.dto.PharmacieDto;
import com.hazem.pharmaciemicroservice.entities.Pharmacie;
import com.hazem.pharmaciemicroservice.repos.PharmacieRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@AllArgsConstructor
@Service
public class PharmacieServiceImpl implements PharmacieService {

    private PharmacieRepository pharmacieRepository;

    @Override
    public PharmacieDto getPharmacieByAddresse(String adresse) {
        Pharmacie ph = pharmacieRepository.findByAdresse(adresse);

        if (ph == null) {
            throw new RuntimeException("Pharmacie avec l'adresse " + adresse + " n'existe pas");
        }

        PharmacieDto pharmacieDto = new PharmacieDto(
                ph.getId(),
                ph.getAdresse(),
                ph.getPharmaName()
        );
        return pharmacieDto;
    }

    public PharmacieDto getPharmacieById(Long id) {
        Optional<Pharmacie> pharmacieOptional = pharmacieRepository.findById(id);

        if (!pharmacieOptional.isPresent()) {
            throw new RuntimeException("Pharmacie avec l'ID " + id + " n'existe pas");
        }

        Pharmacie ph = pharmacieOptional.get();
        PharmacieDto pharmacieDto = new PharmacieDto(
                ph.getId(),
                ph.getAdresse(),
                ph.getPharmaName()
        );
        return pharmacieDto;
    }
}