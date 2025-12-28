package com.medori42.carservice;

import com.medori42.carservice.client.ClientService;
import com.medori42.carservice.model.Car;
import com.medori42.carservice.model.Client;
import com.medori42.carservice.repository.CarRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

/**
 * Main application class for the Car Service.
 *
 * @author Medori42
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class CarServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner initializeDatabase(CarRepository carRepository, ClientService clientService) {
        return args -> {
            try {
                // Fetching clients directly might fail if services start up asynchronously.
                // In a real prod env, we wouldn't do this startup logic or we'd handle retry.
                // For this demo, we assume order or simple retry/failure.
                // The original code did this, so we replicate it.

                // Note: The original code fetched ID 1 and 2.
                // Our ClientService initializes with Medori42 (ID 1), John Doe (ID 2), Jane
                // Smith (ID 3).
                // IDs are generated, so likely 1, 2, 3.

                // We'll wrap in try-catch to avoid crashing if Client Service is down
                try {
                    Client c1 = clientService.clientById(1L);
                    Client c2 = clientService.clientById(2L);

                    if (c1 != null && c2 != null) {
                        System.out.println("**************************");
                        System.out.println("Client 2 retrieved: " + c2.getName());
                        System.out.println("Client 1 retrieved: " + c1.getName());
                        System.out.println("**************************");

                        carRepository.save(new Car(null, "Toyota", "A 25 333", "Corolla", 1L, c2));
                        carRepository.save(new Car(null, "Renault", "B 6 3456", "Megane", 1L, c2));
                        carRepository.save(new Car(null, "Peugeot", "A 55 4444", "301", 2L, c1));

                        System.out.println("Car data initialized successfully.");
                    }
                } catch (Exception ex) {
                    System.err.println("Could not initialize cars from Client Service (Service might be down): "
                            + ex.getMessage());
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }
}
