# TP1 — Cabinet médical : application monolithique

Application Spring Boot unique (Java 21, Maven, Spring Web, Spring Data JPA, H2 et Lombok). Le code est organisé en couches `model`, `repository`, `service` et `web` pour faciliter l'évolution vers une architecture distribuée. Swagger UI permet de tester l'API.

## Objectif et périmètre

Ce TP met en place le noyau d'un cabinet médical dans un seul projet. Il permet de créer et de lister des patients, des médecins et des rendez-vous, ainsi que d'enregistrer une consultation liée à un rendez-vous. La facturation, les notifications et l'IA ne font pas partie de ce TP.

## Travaux réalisés

- Création du projet Maven `cabinetMedicalTp1` (`ma.fsr.tp1:cabinetMedical`).
- Création des entités `Patient`, `Medecin`, `RendezVous` et `Consultation`, avec leurs relations et leurs repositories JPA.
- Mise en place de la logique métier dans la couche service et des opérations REST dans la couche web.
- Configuration de la base H2 en mémoire et de sa console. Les données de test sont créées par requêtes POST.
- Ajout de Swagger UI et de tests automatisés pour faciliter la vérification.

## Architecture et modèle de données

L'application est un monolithe : toutes les couches et toutes les fonctionnalités sont exécutées dans le même processus.

| Couche | Rôle |
| --- | --- |
| `web` | Reçoit les requêtes HTTP et expose les endpoints REST. |
| `service` | Effectue les opérations métier et vérifie les références. |
| `repository` | Accède aux données avec Spring Data JPA. |
| `model` | Contient les entités et leurs relations. |

Chaque domaine (`Patient`, `Medecin`, `RendezVous` et `Consultation`) possède son propre service et son propre contrôleur.

Un rendez-vous référence un patient et un médecin. Comme dans l’exemple du professeur, une date déjà réservée ne peut pas accueillir un autre rendez-vous, même avec un autre médecin ou une heure différente. Une consultation référence un rendez-vous ; l'application accepte au maximum une consultation par rendez-vous.

## Exécution

Prérequis : Java 21 et une connexion Internet pour le premier téléchargement des dépendances.

```bash
./mvnw spring-boot:run
```

Ou, après compilation : `java -jar target/cabinetMedical-0.0.1-SNAPSHOT.jar --server.address=127.0.0.1`. Les commandes ci-dessous utilisent le port 8080. Arrêter avec Ctrl+C dans le terminal de l'application.

- Swagger UI : http://localhost:8080/swagger-ui/index.html
- Console H2 : http://localhost:8080/h2-console — JDBC URL `jdbc:h2:mem:cabinetMedicalTp1DB`, utilisateur `sa`, mot de passe vide.
- Documentation OpenAPI : http://localhost:8080/v3/api-docs

H2 est en mémoire : les données sont effacées à chaque arrêt. Utiliser seulement des données fictives pour ce TP local.

## Endpoints

| Méthode | URL | Fonction |
| --- | --- | --- |
| GET | `/api/patients` | Lister les patients |
| POST | `/api/patients` | Créer un patient |
| GET | `/api/medecins` | Lister les médecins |
| POST | `/api/medecins` | Créer un médecin |
| GET | `/api/rendez-vous` | Lister les rendez-vous |
| POST | `/api/rendez-vous` | Créer un rendez-vous |
| GET | `/api/consultations` | Lister les consultations |
| POST | `/api/consultations` | Enregistrer une consultation |

Les créations réussies renvoient HTTP 201. Une référence inconnue renvoie 404, une entrée invalide 400 et une date de rendez-vous déjà réservée ou une deuxième consultation pour le même rendez-vous 409. Les données initiales s'insèrent par POST.

## Exemples curl

Exécuter dans l'ordre après un démarrage avec une base vide. Utiliser les identifiants retournés si la base contient déjà des données.

```bash
curl -i -X POST http://localhost:8080/api/patients -H 'Content-Type: application/json' -d '{"nom":"Sara Alaoui","dateNaissance":"1998-05-10","genre":"F","telephone":"0612345678"}'
curl -i http://localhost:8080/api/patients
curl -i -X POST http://localhost:8080/api/medecins -H 'Content-Type: application/json' -d '{"nom":"Dr Karim Benali","specialite":"Cardiologie","email":"karim@example.com"}'
curl -i http://localhost:8080/api/medecins
curl -i -X POST http://localhost:8080/api/rendez-vous -H 'Content-Type: application/json' -d '{"dateRdv":"2027-01-15T10:30:00","statut":"PLANIFIE","patient":{"id":1},"medecin":{"id":1}}'
curl -i http://localhost:8080/api/rendez-vous
curl -i -X POST http://localhost:8080/api/consultations -H 'Content-Type: application/json' -d '{"dateConsultation":"2027-01-15","rapport":"Consultation initiale","rendezVous":{"id":1}}'
curl -i http://localhost:8080/api/consultations
```


## Tests

```bash
./mvnw test
```

Les tests vérifient la création et la liste des patients, une entrée invalide et un patient introuvable. Le parcours médecin → rendez-vous → consultation peut aussi être vérifié avec les commandes ci-dessus.

## Captures des tests

La capture ci-dessous a été réalisée dans Chrome avec Swagger UI. Elle montre les groupes d'endpoints ainsi que les résultats des deux tests effectués avec des données fictives :

- `GET /api/patients` : réponse HTTP **200** et liste contenant le patient créé.
- `POST /api/patients` : réponse HTTP **201** et patient créé avec l'identifiant `1`.

![Swagger UI : endpoints et résultats des tests GET et POST patient](screenshots/swagger-tests.png)

[Ouvrir la capture en taille réelle](screenshots/swagger-tests.png)

