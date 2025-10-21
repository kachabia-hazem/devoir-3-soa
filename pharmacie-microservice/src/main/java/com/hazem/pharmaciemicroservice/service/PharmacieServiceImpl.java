package com.hazem.pharmaciemicroservice.service;

import com.hazem.pharmaciemicroservice.dto.PharmacieDto;
import com.hazem.pharmaciemicroservice.entities.Pharmacie;
import com.hazem.pharmaciemicroservice.repos.PharmacieRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@AllArgsConstructor
@Service
public class PharmacieServiceImpl implements PharmacieService {


    private PharmacieRepository pharmacieRepository;

    @Override
    public PharmacieDto getPharmacieByAddresse(String adresse) {
        Pharmacie ph = pharmacieRepository.findByAdresse(adresse);
        PharmacieDto pharmacieDto = new PharmacieDto(
                ph.getId(),
                ph.getAdresse(),
                ph.getPharmaName()
        );
        return pharmacieDto;
    }
}
