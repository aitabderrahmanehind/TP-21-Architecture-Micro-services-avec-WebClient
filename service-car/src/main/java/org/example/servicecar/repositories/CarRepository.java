package org.example.servicecar.repositories;

import org.example.servicecar.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * Interface d'accès aux données pour l'entité Car.
 * Permet les opérations CRUD et des requêtes personnalisées.
 */
public interface CarRepository extends JpaRepository<Car, Long> {

    /**
     * Trouve toutes les voitures associées à un client donné.
     * 
     * @param clientId l'identifiant du client
     * @return une liste de voitures
     */
    List<Car> findByClientId(Long clientId);
}