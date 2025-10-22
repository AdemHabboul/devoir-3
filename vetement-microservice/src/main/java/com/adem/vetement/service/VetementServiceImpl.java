package com.adem.vetement.service;

import com.adem.vetement.dto.VetementDto;
import com.adem.vetement.entities.Vetement;
import com.adem.vetement.repos.VetementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class VetementServiceImpl implements VetementService {
    @Autowired
    VetementRepository vetementRepository;
    @Override
    public VetementDto getVetementByCode(String code) {
        Vetement vet = vetementRepository.findByVetCode(code);
        VetementDto vetementDto = new VetementDto(
                vet.getId(),
                vet.getVetName(),
                vet.getVetCode()
        );
        return vetementDto;
    }
}
