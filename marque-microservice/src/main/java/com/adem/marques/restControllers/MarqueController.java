package com.adem.marques.restControllers;
import com.adem.marques.dto.APIResponseDto;
import com.adem.marques.dto.MarqueDto;
import com.adem.marques.service.MarqueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;
@RestController
@RequestMapping("/api/marques")
@AllArgsConstructor
public class MarqueController {
    private MarqueService marquesService;
    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getMarqueById(@PathVariable("id")
                                                     Long id )
    {
        return new ResponseEntity<APIResponseDto>(
                marquesService.getMarqueById(id), HttpStatus.OK);
    }
}
