package org.example.servicecar.services;

import org.example.servicecar.entities.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class ClientApi {
    private static final Logger logger = LoggerFactory.getLogger(ClientApi.class);

    private final WebClient.Builder builder;

    public ClientApi(WebClient.Builder builder) {
        this.builder = builder;
    }

    public Client findClientById(Long id) {
        logger.debug("Calling SERVICE-CLIENT for client id={}", id);
        try {
            return builder.build()
                    .get()
                    .uri("http://SERVICE-CLIENT/api/clients/" + id)
                    .retrieve()
                    .bodyToMono(Client.class)
                    .block();
        } catch (Exception e) {
            logger.warn("Failed to fetch client {}: {}", id, e.getMessage());
            return null;
        }
    }
}