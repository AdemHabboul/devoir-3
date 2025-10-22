package com.adem.vetement.restControllers;
import com.adem.vetement.config.Configuration;
import com.adem.vetement.dto.VetementDto;
import com.adem.vetement.service.VetementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;
@RestController
@RequestMapping("/api/vetements")
public class VetementController {
    private VetementService vetementService;

    @Value("${build.version}")
    private String buildVersion;

    @Autowired
    Configuration configuration;



    public VetementController(VetementService vetementService) {
        this.vetementService = vetementService;
    }


    @GetMapping("{code}")
    public ResponseEntity<VetementDto> getVetByCode(@PathVariable("code")
                                                      String code )
    {
        return new ResponseEntity<VetementDto>(
                vetementService.getVetementByCode(code),
                HttpStatus.OK);
    }


    @GetMapping("/version")
    public ResponseEntity<String> version()
    {
        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
    }


    @GetMapping("/author")
    public ResponseEntity<String> retrieveAuthorInfo() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(configuration.getName()+" "+configuration.getEmail() );
    }

}