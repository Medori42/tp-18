package com.medori42.carservice.client;

import com.medori42.carservice.model.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign Client for communicating with the Client Service.
 *
 * @author Medori42
 */
@FeignClient(name = "CLIENT-SERVICE")
public interface ClientService {

    @GetMapping(path = "/client/{id}")
    Client clientById(@PathVariable Long id);
}
