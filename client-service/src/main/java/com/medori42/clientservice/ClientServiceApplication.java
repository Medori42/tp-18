package com.medori42.clientservice;

import com.medori42.clientservice.model.Client;
import com.medori42.clientservice.repository.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

/**
 * Main application class for the Client Service.
 * Registers with Eureka and provides client management APIs.
 *
 * @author Medori42
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ClientServiceApplication {

    /**
     * Main method to start the Client Service.
     *
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        SpringApplication.run(ClientServiceApplication.class, args);
    }

    /**
     * Initializes the H2 database with demo data.
     *
     * @param clientRepository Repository to save clients.
     * @return CommandLineRunner instance.
     */
    @Bean
    public CommandLineRunner initializeDatabase(ClientRepository clientRepository) {
        return args -> {
            clientRepository.save(new Client(null, "Medori42", 23f));
            clientRepository.save(new Client(null, "John Doe", 22f));
            clientRepository.save(new Client(null, "Jane Smith", 25f));
        };
    }
}
