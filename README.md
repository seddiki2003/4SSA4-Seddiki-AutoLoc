# AutoLoc — Projet DevOps (ESPRIT 4SSA4)

Application Spring Boot de gestion de location de voitures, utilisee comme support
pour la mise en place d'une chaine CI/CD complete avec Jenkins et Docker.

**Etudiant :** Seddiki Mohamed Amine — Classe 4SSA4
**Module :** DevOps — UP ASI

## Stack technique

| Couche | Technologie |
|---|---|
| Backend | Spring Boot 4.1.1 (Java 17) |
| Persistance | Spring Data JPA / Hibernate |
| Base de donnees | MySQL (H2 en memoire pour les tests) |
| Documentation API | SpringDoc OpenAPI (Swagger UI) |
| Build | Apache Maven |
| CI/CD | Jenkins (Pipeline declaratif) |
| Conteneurisation | Docker |
| Registre d'images | Docker Hub |

## Pipeline CI/CD

Le pipeline est decrit dans le `Jenkinsfile` place a la racine du depot.
Il est execute par un job Jenkins de type **Pipeline** (Pipeline script from SCM).

| # | Stage | Role |
|---|---|---|
| 1 | Checkout | Recuperation du code source depuis ce depot Git |
| 2 | Build | `mvn clean package` — compilation et packaging du jar |
| 3 | Tests | `mvn test` — execution des tests unitaires (base H2) |
| 4 | Docker Build | Construction de l'image a partir du `Dockerfile` |
| 5 | Docker Push | Publication de l'image sur Docker Hub |

Actions post-build : `docker logout`, archivage du jar et publication des
rapports de tests (JUnit).

### Declenchement

Le pipeline est declenche automatiquement par **scrutation SCM** (`* * * * *`) :
chaque `git push` sur la branche `main` lance un nouveau build.

## Image Docker

Image publiee sur Docker Hub :

```
medseddiki/seddiki-mohamedamine-4ssa4-projet:latest
```

Pour la recuperer et l'executer :

```bash
docker pull medseddiki/seddiki-mohamedamine-4ssa4-projet:latest
docker run -p 8080:8080 medseddiki/seddiki-mohamedamine-4ssa4-projet:latest
```

Chaque build publie deux tags : le numero de build Jenkins et `latest`.

## Lancer le projet en local

```bash
mvn clean package
java -jar target/autoloc-0.0.1-SNAPSHOT.jar
```

L'application demarre sur `http://localhost:8080`.
Documentation de l'API : `http://localhost:8080/swagger-ui.html`

## Structure du depot

```
.
├── src/                  Code source Spring Boot
├── pom.xml               Configuration Maven
├── Dockerfile            Construction de l'image (JRE 17 Alpine)
├── .dockerignore         Fichiers exclus du contexte de build
├── Jenkinsfile           Definition du pipeline CI/CD
└── AutoLoc_Postman_Collection.json
```

### Webhook

Un webhook GitHub (expose via ngrok) notifie Jenkins a chaque push :
le pipeline demarre immediatement, sans attendre la scrutation SCM.
