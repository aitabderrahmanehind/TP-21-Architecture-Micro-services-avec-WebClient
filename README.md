# 🚗 Système de Gestion de Parc Automobile (Microservices)

## 📝 Description

Ce projet est une architecture microservices complète pour la gestion de véhicules et de clients. Il démontre l'utilisation de **Spring Boot**, **Spring Cloud Eureka**, et **OpenFeign**/**WebClient** pour la communication inter-services.

L'objectif est de fournir une API modulaire permettant de :
- Gérer un fichier client.
- Gérer un parc automobile.
- Associer des voitures à des clients.

## 🏗️ Architecture

Le système est composé de 3 services principaux :

| Service | Port | Description |
|---------|------|-------------|
| **Eureka Server** | `8761` | Serveur de découverte (Service Registry) |
| **Service Client** | `8088` | Gestion des clients (BDD MySQL `clientservicedb`) |
| **Service Car** | `8089` | Gestion des voitures (BDD MySQL `carservicedb`) |

## 🛠️ Technologies

- **Java 17**
- **Spring Boot 3.x**
- **Spring Cloud 2024.x** (Eureka Discovery)
- **H2 / MySQL** (Persistence)
- **Lombok**
- **Maven**

## 🚀 Démarrage Rapide

### 1. Démarrer Eureka Server
```bash
cd eureka-server
./gradlew bootRun
```
Accédez au dashboard : `http://localhost:8761`

![Dashboard Eureka](dashboard.png)
*Vue du Dashboard Eureka avec les instances enregistrées*

### 2. Démarrer Service Client
```bash
cd service-client
mvn spring-boot:run
```
Swagger UI (si activé) : `http://localhost:8088/swagger-ui.html`

### 3. Démarrer Service Car
```bash
cd service-car
mvn spring-boot:run
```

## 📸 Aperçu des Fonctionnalités

### Gestion des Clients

**Liste des clients :**
![Liste Clients](client_list.png)

**Création d'un client :**
![Création Client](client_create.png)

### Gestion des Voitures

**Liste des voitures (avec clients associés) :**
![Liste Voitures](car_list.png)

**Voitures d'un client spécifique :**
![Voitures Client](car_client_list.png)

## 🔄 Communication Inter-services

Le `Service Car` utilise `WebClient` (ou `FeignClient`) pour interroger le `Service Client` afin de récupérer les détails du propriétaire de chaque véhicule.

![Test WebClient](webclient_test.png)
