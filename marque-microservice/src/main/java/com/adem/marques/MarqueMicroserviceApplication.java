package com.adem.marques;

import com.adem.marques.entities.Marque;
import com.adem.marques.repos.MarqueRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;


@EnableFeignClients
@SpringBootApplication
public class MarqueMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MarqueMicroserviceApplication.class, args);
    }


    @Bean
    CommandLineRunner commandLineRunner(MarqueRepository marqueRepository) {
        return args -> {
            marqueRepository.save(Marque.builder()
                    .marqueName("Nike")
                    .description("JUST DO IT")
                    .vetCode("shoes")
                    .build());

        };
    }




    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }
}
