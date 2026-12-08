# Micro-service de gestion de comptes bancaires

Micro-service **Spring Boot 3** de gestion de comptes bancaires : entité JPA, DAO Spring Data, API REST,
documentation Swagger, API Spring Data REST avec projections, DTOs / Mappers, couche service et API GraphQL.

**Auteur : Badr Sekkat**

---

## Technologies

| Domaine | Choix |
|---|---|
| Langage / build | Java 17+, Maven |
| Framework | Spring Boot 3.4.5 |
| Persistance | Spring Data JPA + base **H2** en mémoire |
| Productivité | Lombok |
| API REST | Spring Web, Bean Validation |
| Documentation | springdoc-openapi (Swagger UI) |
| API hypermédia | Spring Data REST (projections) |
| API GraphQL | Spring for GraphQL (+ GraphiQL) |
| Tests | JUnit 5, Mockito, `@DataJpaTest`, MockMvc, `@GraphQlTest` |

## Démarrage rapide

Prérequis : JDK 17 ou plus, Maven 3.9+ (ou un IDE : IntelliJ IDEA, Eclipse, VS Code).

```bash
mvn spring-boot:run     # démarrer le micro-service sur http://localhost:8080
mvn test                # exécuter les tests
```

Au démarrage, 3 comptes de démonstration sont créés (`DataInitializer`).

| Ressource | URL |
|---|---|
| API REST (DTOs + service) | http://localhost:8080/api/comptes |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| Spécification OpenAPI (JSON) | http://localhost:8080/v3/api-docs |
| Spring Data REST | http://localhost:8080/data/comptes |
| Projection `mobile` | http://localhost:8080/data/comptes?projection=mobile |
| Projection `resume` | http://localhost:8080/data/comptes?projection=resume |
| Recherche par type | http://localhost:8080/data/comptes/search/byType?t=COURANT |
| GraphQL (endpoint) | `POST` http://localhost:8080/graphql |
| GraphiQL (interface) | http://localhost:8080/graphiql |
| Console H2 | http://localhost:8080/h2-console (JDBC URL : `jdbc:h2:mem:comptes-db`, user : `sa`, mot de passe vide) |

> Spring Data REST est volontairement exposé sous `/data` afin de ne pas entrer en conflit avec le contrôleur REST `/api/comptes`.

---

## Correspondance avec le travail demandé

| # | Travail à faire | Réalisation |
|---|---|---|
| 1 | Projet Spring Boot (Web, Spring Data JPA, H2, Lombok) | `pom.xml` |
| 2 | Entité JPA `Compte` | `entities/Compte.java` (+ enum `TypeCompte`) |
| 3 | Interface `CompteRepository` | `repositories/CompteRepository.java` |
| 4 | Test de la couche DAO | `CompteRepositoryTest` (`@DataJpaTest`) |
| 5 | Web service RESTful | `web/CompteRestController.java` |
| 6 | Test avec Postman | `postman/comptes.postman_collection.json` + `CompteRestControllerTest` |
| 7 | Documentation Swagger | `config/OpenApiConfig.java`, Swagger UI sur `/swagger-ui.html` |
| 8 | Spring Data REST + projections | `@RepositoryRestResource` + `entities/projections/*` |
| 9 | DTOs et Mappers | `dto/*`, `mappers/CompteMapper.java` |
| 10 | Couche service (métier) | `services/CompteService` + `CompteServiceImpl` |
| 11 | Web service GraphQL | `web/CompteGraphQLController.java` + `graphql/schema.graphqls` |

## Structure du projet

```text
comptes-service
├── pom.xml
├── postman/comptes.postman_collection.json
└── src
    ├── main
    │   ├── java/com/badr/comptes
    │   │   ├── ComptesServiceApplication.java
    │   │   ├── entities/            Compte
    │   │   │   └── projections/     CompteMobileProjection, CompteResumeProjection
    │   │   ├── enums/               TypeCompte (COURANT, EPARGNE)
    │   │   ├── repositories/        CompteRepository (Spring Data + Spring Data REST)
    │   │   ├── dto/                 CompteRequestDTO, CompteResponseDTO
    │   │   ├── mappers/             CompteMapper
    │   │   ├── services/            CompteService, CompteServiceImpl
    │   │   ├── exceptions/          CompteNotFoundException
    │   │   ├── web/                 CompteRestController, CompteGraphQLController,
    │   │   │                        GlobalExceptionHandler, GraphQlExceptionAdvice
    │   │   └── config/              OpenApiConfig, RestDataConfig, DataInitializer
    │   └── resources
    │       ├── application.properties
    │       └── graphql/schema.graphqls
    └── test/java/com/badr/comptes   tests DAO, service, REST/Data REST, GraphQL
```

Architecture en couches :

```text
Client ─► Controller (REST / GraphQL) ─► Service ─► Repository ─► H2
              │  DTO ◄──── Mapper ────► Entité
              └─ Spring Data REST (/data) expose directement le Repository
```

---

## Détail des étapes

### 1-3. Projet, entité et DAO
`Compte` possède : `id` (auto-généré), `solde`, `dateCreation` (renseignée automatiquement à la création) et
`type` (`COURANT` ou `EPARGNE`). `CompteRepository` étend `JpaRepository<Compte, Long>` et ajoute `findByType`.

### 4. Test du DAO
`CompteRepositoryTest` vérifie l'enregistrement, la génération de l'id et de la date, `findAll`,
`findByType`, `findById` et la suppression.

### 5-6. API REST et test Postman
| Méthode | URL | Description |
|---|---|---|
| GET | `/api/comptes` | liste (filtre optionnel `?type=COURANT`) |
| GET | `/api/comptes/{id}` | consulter un compte |
| POST | `/api/comptes` | créer (201) |
| PUT | `/api/comptes/{id}` | modifier |
| DELETE | `/api/comptes/{id}` | supprimer (204) |

Corps JSON pour POST / PUT :

```json
{ "solde": 5000.0, "type": "COURANT" }
```

Erreurs : `404` si le compte n'existe pas, `400` si les données sont invalides (solde négatif, type absent).

**Postman** : *Import* → sélectionner `postman/comptes.postman_collection.json`. La collection contient des requêtes
REST, Spring Data REST et GraphQL ; la variable `baseUrl` vaut `http://localhost:8080`.

Exemple avec curl :

```bash
curl -X POST http://localhost:8080/api/comptes \
     -H "Content-Type: application/json" \
     -d '{"solde": 5000, "type": "COURANT"}'
```

### 7. Swagger
Ouvrir http://localhost:8080/swagger-ui.html, déplier *Comptes*, puis tester chaque opération avec **Try it out**.
Seule l'API `/api/**` est documentée (`springdoc.paths-to-match`).

### 8. Spring Data REST et projections
`CompteRepository` est annoté `@RepositoryRestResource(path = "comptes")` : l'API CRUD hypermédia (HAL) est générée
automatiquement sous `/data/comptes`. Deux projections sont définies :

- `mobile` → `id`, `solde`, `type` : `/data/comptes?projection=mobile`
- `resume` → `solde` : `/data/comptes?projection=resume`

### 9. DTOs et Mappers
`CompteRequestDTO` (entrée, avec validations) et `CompteResponseDTO` (sortie). `CompteMapper` convertit
entité ↔ DTO, de sorte que l'entité JPA n'est jamais exposée directement par l'API `/api/comptes`.

### 10. Couche service
`CompteService` / `CompteServiceImpl` contiennent la logique métier (recherche, règles sur le solde,
levée de `CompteNotFoundException`) et sont transactionnels. Les contrôleurs REST et GraphQL ne dépendent que du service.

### 11. GraphQL
Le schéma est dans `src/main/resources/graphql/schema.graphqls`. Ouvrir http://localhost:8080/graphiql :

```graphql
# Requêtes
{ comptes { id solde dateCreation type } }
{ compteById(id: 1) { id solde type } }
{ comptesByType(type: COURANT) { id solde } }

# Mutations
mutation { saveCompte(compte: {solde: 4200, type: EPARGNE}) { id solde type } }
mutation { updateCompte(id: 1, compte: {solde: 9999, type: COURANT}) { id solde } }
mutation { deleteCompte(id: 1) }
```

Le schéma est aussi consultable sur http://localhost:8080/graphql/schema.

---

## Tests automatisés

```bash
mvn test
```

| Classe | Objet |
|---|---|
| `CompteRepositoryTest` | couche DAO (`@DataJpaTest`) |
| `CompteServiceTest` | logique métier (Mockito) |
| `CompteRestControllerTest` | CRUD `/api/comptes`, validation, Spring Data REST et projections (MockMvc) |
| `CompteGraphQLControllerTest` | requêtes et mutations GraphQL (`@GraphQlTest`) |

---

Projet réalisé par **Badr Sekkat**.
