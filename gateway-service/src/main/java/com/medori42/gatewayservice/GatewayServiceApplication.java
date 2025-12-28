package com.medori42.gatewayservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

/**
 * Main application class for the API Gateway.
 * Configures dynamic and static routing strategies.
 *
 * @author Medori42
 */
@SpringBootApplication
public class GatewayServiceApplication {

    /**
     * Main method to start the Gateway Service.
     *
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
    }

    /**
     * Configures dynamic routing based on Eureka service discovery.
     *
     * @param rdc Reactive discovery client.
     * @param dlp Discovery locator properties.
     * @return DiscoveryClientRouteDefinitionLocator.
     */
    @Bean
    public DiscoveryClientRouteDefinitionLocator dynamicRoutes(
            ReactiveDiscoveryClient rdc, DiscoveryLocatorProperties dlp) {
        return new DiscoveryClientRouteDefinitionLocator(rdc, dlp);
    }

    /**
     * Configures static routes for specific services.
     *
     * @param builder Route locator builder.
     * @return RouteLocator.
     */
    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                // Route to Client Service
                .route(r -> r.path("/clients/**").uri("lb://CLIENT-SERVICE"))
                // Route to Car Service
                .route(r -> r.path("/cars/**").uri("lb://CAR-SERVICE"))
                .build();
    }
}
