package com.medori42.carservice.repository;

import com.medori42.carservice.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * Repository for Car entity.
 *
 * @author Medori42
 */
public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByClientId(Long clientId);
}
