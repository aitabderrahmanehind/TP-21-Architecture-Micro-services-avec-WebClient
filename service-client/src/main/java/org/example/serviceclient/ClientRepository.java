package org.example.serviceclient;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interface Repository pour l'entité Client.
 * Gère l'accès à la base de données.
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}
