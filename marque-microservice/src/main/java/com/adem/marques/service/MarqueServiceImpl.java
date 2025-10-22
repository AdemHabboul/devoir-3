package com.adem.marques.service;
import com.adem.marques.dto.APIResponseDto;
import com.adem.marques.dto.MarqueDto;
import com.adem.marques.dto.VetementDto;
import com.adem.marques.entities.Marque;
import com.adem.marques.repos.MarqueRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class MarqueServiceImpl implements MarqueService {
    //private WebClient webClient;
    private APIClient apiClient;
    private MarqueRepository marqueRepository;
    @Override
    public APIResponseDto getMarqueById(Long id) {
        Marque marque = marqueRepository.findById(id).get();
//        VetementDto vetementDto = webClient.get()
//                .uri("http://localhost:8080/api/vetements/" +
//                        marque.getVetCode())
//                .retrieve()
//                .bodyToMono(VetementDto.class)
//                .block();
        VetementDto vetementDto = apiClient.getDepByCode(marque.getVetCode());


        MarqueDto marqueDto = new MarqueDto(
                marque.getId(),
                marque.getMarqueName(),
                marque.getDescription(),
                marque.getVetCode(),
                vetementDto.getVetName()

        );
        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setMarqueDto(marqueDto);
        apiResponseDto.setVetementDto(vetementDto);
        return apiResponseDto;
    }
    }
