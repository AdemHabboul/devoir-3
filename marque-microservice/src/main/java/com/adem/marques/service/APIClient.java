package com.adem.marques.service;

import com.adem.marques.dto.VetementDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//@FeignClient(url = "http://localhost:8080", value = "VETEMENT")
@FeignClient(name = "VETEMENT")
public interface APIClient {
    @GetMapping("api/vetements/{vetement-code}")
    VetementDto getDepByCode(@PathVariable("vetement-code")   String vetementCode);
}