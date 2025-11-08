package com.hazem.medicamentmicroservice;

import com.hazem.medicamentmicroservice.entities.Medicament;
import com.hazem.medicamentmicroservice.repos.MedicamentRepository;
import com.hazem.medicamentmicroservice.service.MedicamentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@EnableFeignClients

@SpringBootApplication
public class MedicamentMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MedicamentMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(MedicamentService medicamentService, MedicamentRepository medicamentRepository) {
        return args -> {
            medicamentRepository.save(Medicament.builder()
                    .name("doliprane")
                    .description("pour la fievre")
                            .adresse("tilel")
                    .build());
        };
    }
    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }
}
