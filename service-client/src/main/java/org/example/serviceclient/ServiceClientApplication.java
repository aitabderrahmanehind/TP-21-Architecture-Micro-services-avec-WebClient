package org.example.serviceclient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Point d'entrée du microservice de gestion des clients.
 */
@SpringBootApplication
public class ServiceClientApplication {

    private static final Logger journal = LoggerFactory.getLogger(ServiceClientApplication.class);

    public static void main(String[] args) {
        ConfigurableApplicationContext contexte = SpringApplication.run(ServiceClientApplication.class, args);
        journal.info(">>> Le Microservice 'Service-Client' est prêt ! Profils actifs: {}",
                String.join(",", contexte.getEnvironment().getActiveProfiles()));
    }

}
