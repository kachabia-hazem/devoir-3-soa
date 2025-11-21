package com.hazem.gatewayserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayserverApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayserverApplication.class, args);
    }

//    @Bean
//    public RouteLocator myRouteConfig(RouteLocatorBuilder routeLocatorBuilder) {
//        return routeLocatorBuilder.routes()
//                .route("pharmacie-service", p -> p
//                        .path("/api/pharmacies/**")
//                        .filters(f -> f.circuitBreaker(config ->
//                                config.setName("pharmacieCircuitBreaker")
//                        ))
//                        .uri("lb://PHARMACIE-MICROSERVICE"))
//                .route("medicament-service", p -> p
//                        .path("/api/medicaments/**")
//                        .filters(f -> f.circuitBreaker(config ->
//                                config.setName("medicamentCircuitBreaker")
//
//                                        .setFallbackUri("forward:/contactAdmin")))
//                        .uri("lb://MEDICAMENT"))
//                .build();
//    }
}