package com.hazem.medicamentmicroservice.service;

import com.hazem.medicamentmicroservice.dto.APIResponseDto;
import com.hazem.medicamentmicroservice.dto.MedicamentDto;

public interface MedicamentService {
    APIResponseDto getMedicamentById(long id);

}
