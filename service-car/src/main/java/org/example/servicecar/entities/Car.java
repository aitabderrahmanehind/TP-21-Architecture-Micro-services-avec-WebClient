package org.example.servicecar.entities;

import jakarta.persistence.*;

/**
 * Entité représentant un véhicule dans le système.
 * Lié à un client via clientId.
 */
@Entity
@Table(name = "t_car") // Modification du nom de la table
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "brand_name")
    private String marque;

    @Column(name = "model_ref")
    private String model; // Renamed from modele

    private Long clientId;

    @Transient
    private Client client;

    public Car() {
    }

    public Car(Long id, String marque, String model, Long clientId) {
        this.id = id;
        this.marque = marque;
        this.model = model;
        this.clientId = clientId;
    }

    @Override
    public String toString() {
        return "Voiture [id=" + id + ", marque=" + marque + ", model=" + model + ", clientId=" + clientId + "]";
    }

    // --- ACCESSEURS ET MUTATEURS ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModel() {
        return model;
    } // Changed getter name

    public void setModel(String model) {
        this.model = model;
    } // Changed setter name

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }
}
