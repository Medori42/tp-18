package com.medori42.clientservice.repository;

import com.medori42.clientservice.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for Client entity operations.
 *
 * @author Medori42
 */
public interface ClientRepository extends JpaRepository<Client, Long> {
}
