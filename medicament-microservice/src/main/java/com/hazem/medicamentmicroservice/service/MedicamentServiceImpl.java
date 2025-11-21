package com.hazem.medicamentmicroservice.service;

import com.hazem.medicamentmicroservice.dto.APIResponseDto;
import com.hazem.medicamentmicroservice.dto.MedicamentDto;
import com.hazem.medicamentmicroservice.dto.PharmacieDto;
import com.hazem.medicamentmicroservice.entities.Medicament;
import com.hazem.medicamentmicroservice.repos.MedicamentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class MedicamentServiceImpl  implements MedicamentService {
    private MedicamentRepository medicamentRepository;
    //private WebClient webClient;

    private APIClient apiClient;


    @Override
    public APIResponseDto getMedicamentById(long id) {
        String pname;
        Medicament medicament = medicamentRepository.findById(id).get();

       /* PharmacieDto pharmacieDtoDto = webClient.get()
                .uri("http://localhost:8050/api/pharmacies/" +
                        medicament.getAdresse())
                .retrieve()
                .bodyToMono(PharmacieDto.class)
                .block();*/
        PharmacieDto pharmacieDtoDto =apiClient.getPharmacie(medicament.getAdresse());

        if(pharmacieDtoDto==null)
            pname="undifined";


        else
            pname=pharmacieDtoDto.getPharmaName();


         MedicamentDto medicamentDto= new MedicamentDto(
                medicament.getId(),
                medicament.getName(),
                medicament.getDescription(),
                medicament.getAdresse(),
                 pname


        );
        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setMedicament(medicamentDto);
        apiResponseDto.setPharmacie(pharmacieDtoDto);
        return apiResponseDto;
    }
}
