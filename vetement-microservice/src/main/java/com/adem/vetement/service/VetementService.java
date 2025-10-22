package com.adem.vetement.service;
import com.adem.vetement.dto.VetementDto;
public interface VetementService {
    VetementDto getVetementByCode(String code);
}
