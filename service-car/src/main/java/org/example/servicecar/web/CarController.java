package org.example.servicecar.web;

import org.example.servicecar.entities.Car;
import org.example.servicecar.repositories.CarRepository;
import org.example.servicecar.services.ClientApi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Contrôleur REST pour la gestion des voitures.
 * Expose les endpoints pour créer et récupérer les véhicules.
 */
@RestController
@RequestMapping("/api/cars")
public class CarController {

    private static final Logger journal = LoggerFactory.getLogger(CarController.class);

    private final CarRepository carRepository;
    private final ClientApi clientService;

    public CarController(CarRepository carRepository, ClientApi clientService) {
        this.carRepository = carRepository;
        this.clientService = clientService;
    }

    /**
     * Enregistre une nouvelle voiture.
     * 
     * @param car la voiture à enregistrer
     * @return la voiture sauvegardée
     */
    @PostMapping
    public Car save(@RequestBody Car car) {
        journal.info("Tentative d'enregistrement de la voiture: {}", car);
        return carRepository.save(car);
    }

    /**
     * Récupère toutes les voitures et enrichit avec les données client.
     * 
     * @return liste des voitures
     */
    @GetMapping
    public List<Car> findAll() {
        journal.info("Récupération de la liste complète des voitures...");
        List<Car> voitures = carRepository.findAll();

        voitures.forEach(v -> {
            if (v.getClientId() != null) {
                try {
                    v.setClient(clientService.findClientById(v.getClientId()));
                } catch (Exception e) {
                    journal.warn("Impossible de récupérer le client pour la voiture ID={}", v.getId());
                }
            }
        });

        return voitures;
    }

    /**
     * Récupère les voitures d'un client spécifique.
     * 
     * @param clientId ID du client
     * @return liste des voitures du client
     */
    @GetMapping("/byClient/{clientId}")
    public List<Car> findByClient(@PathVariable Long clientId) {
        journal.info("Recherche des voitures pour le client ID={}", clientId);
        List<Car> voitures = carRepository.findByClientId(clientId);

        voitures.forEach(v -> v.setClient(clientService.findClientById(clientId)));

        return voitures;
    }
}
