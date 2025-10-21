package com.hazem.pharmaciemicroservice;

import com.hazem.pharmaciemicroservice.entities.Pharmacie;
import com.hazem.pharmaciemicroservice.repos.PharmacieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PharmacieMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PharmacieMicroserviceApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(PharmacieRepository pharmacieRepository) {
        return args -> {
            pharmacieRepository.save(Pharmacie.builder()
                    .PharmaName("pharmacie dwe")
                    .adresse("tilel")
                    .build());
            pharmacieRepository.save(Pharmacie.builder()
                    .PharmaName("pharmacie si wii")
                    .adresse("beni khra")
                    .build());
        };
    }
}
