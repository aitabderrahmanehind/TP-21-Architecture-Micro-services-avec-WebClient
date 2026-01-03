package org.example.serviceclient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Contrôleur REST pour la gestion des clients.
 */
@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private static final Logger journal = LoggerFactory.getLogger(ClientController.class);

    private final ClientRepository clientRepository;

    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    /**
     * Récupère la liste de tous les clients.
     * 
     * @return liste des clients
     */
    @GetMapping
    public List<Client> findAll() {
        journal.info("Consultation de tous les clients...");
        return clientRepository.findAll();
    }

    /**
     * Recherche un client par son identifiant.
     * 
     * @param id identifiant du client
     * @return le client trouvé ou null
     */
    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) {
        journal.info("Recherche du client avec ID: {}", id);
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));
    }

    /**
     * Enregistre un nouveau client.
     * 
     * @param c le client à sauvegarder
     * @return le client sauvegardé
     */
    @PostMapping
    public Client save(@RequestBody Client c) {
        journal.info("Enregistrement du client: {}", c.getFullName());
        return clientRepository.save(c);
    }
}