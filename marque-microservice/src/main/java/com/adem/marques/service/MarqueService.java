package com.adem.marques.service;

import com.adem.marques.dto.APIResponseDto;
import com.adem.marques.dto.MarqueDto;

public interface MarqueService {
    APIResponseDto getMarqueById(Long id);
}
