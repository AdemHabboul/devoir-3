package com.adem.vetement;

import com.adem.vetement.entities.Vetement;
import com.adem.vetement.repos.VetementRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class VetementMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(VetementMicroserviceApplication.class, args);
    }




    @Bean
    CommandLineRunner commandLineRunner(VetementRepository vetementRepository) {
        return args -> {
            vetementRepository.save(Vetement.builder()
                    .vetName("AIR FORCE 1")
                    .vetCode("shoes")
                    .build());
            vetementRepository.save(Vetement.builder()
                    .vetName("Marketing")
                    .vetCode("MK")
                    .build());
        };
    }
}
