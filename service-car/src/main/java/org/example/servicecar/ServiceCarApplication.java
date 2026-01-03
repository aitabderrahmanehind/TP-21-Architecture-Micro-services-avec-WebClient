package org.example.servicecar;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Point d'entrée du microservice de gestion des voitures.
 * Ce service permet d'enregistrer et de consulter les véhicules.
 */
@SpringBootApplication
public class ServiceCarApplication {

    private static final Logger journal = LoggerFactory.getLogger(ServiceCarApplication.class);

    public static void main(String[] args) {
        ConfigurableApplicationContext contexte = SpringApplication.run(ServiceCarApplication.class, args);
        journal.info(">>> Le Microservice 'Service-Car' est opérationnel ! Profils actifs: {}",
                String.join(",", contexte.getEnvironment().getActiveProfiles()));
    }

}
