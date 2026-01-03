package org.example.serviceclient;

import jakarta.persistence.*;

/**
 * Entité représentant un client dans le système.
 */
@Entity
@Table(name = "t_client") // Changement du nom de la table
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name")
    private String fullName; // Renamed from nom

    private Float age;

    public Client() {
    }

    public Client(Long id, String fullName, Float age) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
    }

    // --- GETTERS ET SETTERS ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    } // Renamed getter

    public void setFullName(String fullName) {
        this.fullName = fullName;
    } // Renamed setter

    public Float getAge() {
        return age;
    }

    public void setAge(Float age) {
        this.age = age;
    }
}
