package org.example.eurekaserver;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Serveur d'enregistrement Eureka.
 * Agit comme un annuaire pour les microservices.
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {

    private static final Logger journal = LoggerFactory.getLogger(EurekaServerApplication.class);

    public static void main(String[] args) {
        ConfigurableApplicationContext contexte = SpringApplication.run(EurekaServerApplication.class, args);
        journal.info(">>> Le Serveur Eureka est en ligne ! Profils actifs: {}",
                String.join(",", contexte.getEnvironment().getActiveProfiles()));
    }

}
