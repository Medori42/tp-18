package com.medori42.carservice.controller;

import com.medori42.carservice.client.ClientService;
import com.medori42.carservice.model.Car;
import com.medori42.carservice.model.Client;
import com.medori42.carservice.repository.CarRepository;
import com.medori42.carservice.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Car Service.
 *
 * @author Medori42
 */
@RestController
@RequiredArgsConstructor
public class CarController {

    private final CarRepository carRepository;
    private final CarService carService;
    private final ClientService clientService;

    @GetMapping(value = "/cars", produces = { "application/json" })
    public ResponseEntity<Object> findAll() {
        try {
            List<Car> cars = carRepository.findAll();
            return ResponseEntity.ok(cars);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching cars: " + e.getMessage());
        }
    }

    @GetMapping("/cars/{id}")
    public ResponseEntity<Object> findById(@PathVariable Long id) {
        try {
            Car car = carRepository.findById(id)
                    .orElseThrow(() -> new Exception("Car not found"));

            Client client = clientService.clientById(car.getClientId());
            car.setClient(client);

            return ResponseEntity.ok(car);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Car not found with ID: " + id);
        }
    }

    @GetMapping("/cars/client/{id}")
    public ResponseEntity<List<Car>> findByClient(@PathVariable Long id) {
        try {
            Client client = clientService.clientById(id);
            if (client != null) {
                List<Car> cars = carRepository.findByClientId(id);
                return ResponseEntity.ok(cars);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/cars/{clientId}")
    public ResponseEntity<Object> save(@PathVariable Long clientId, @RequestBody Car car) {
        try {
            Client client = clientService.clientById(clientId);

            if (client != null) {
                car.setClient(client);
                car.setClientId(clientId);
                Car savedCar = carService.saveCar(car);
                return ResponseEntity.ok(savedCar);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Client not found with ID: " + clientId);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error saving car: " + e.getMessage());
        }
    }

    @PutMapping("/cars/{id}")
    public ResponseEntity<Object> update(@PathVariable Long id, @RequestBody Car updatedCar) {
        try {
            Car existingCar = carRepository.findById(id)
                    .orElseThrow(() -> new Exception("Car not found with ID: " + id));

            if (updatedCar.getLicensePlate() != null && !updatedCar.getLicensePlate().isEmpty()) {
                existingCar.setLicensePlate(updatedCar.getLicensePlate());
            }
            if (updatedCar.getBrand() != null && !updatedCar.getBrand().isEmpty()) {
                existingCar.setBrand(updatedCar.getBrand());
            }
            if (updatedCar.getModel() != null && !updatedCar.getModel().isEmpty()) {
                existingCar.setModel(updatedCar.getModel());
            }

            Car savedCar = carRepository.save(existingCar);
            return ResponseEntity.ok(savedCar);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating car: " + e.getMessage());
        }
    }
}
