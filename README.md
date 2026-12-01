# TP 15 : Service GraphQL avec Spring Boot (`banque-service`)

> **Cours :** Architecture Microservices : Conception, Déploiement et Orchestration  
> **Auteur :** Moad Moussaoui

---

## 🎯 Objectifs du TP

1. Créer un microservice **Spring Boot** intégrant **Spring for GraphQL**, **Spring Data JPA** et **H2 Database**.
2. Définir un schéma GraphQL complet (`schema.graphqls`) avec des types, énumérations, requêtes (`Query`), mutations (`Mutation`) et types d'entrée (`input`).
3. Implémenter le contrôleur `CompteControllerGraphQL` avec `@QueryMapping`, `@MutationMapping` et `@Argument`.
4. Personnaliser la gestion des erreurs GraphQL via `DataFetcherExceptionResolverAdapter` (`GraphQLExceptionHandler`).
5. Intégrer la gestion des **Transactions** (`DEPOT`, `RETRAIT`) liées aux comptes bancaires et exposer les statistiques globales.
6. Valider l'API GraphQL avec l'interface interactive **GraphiQL** (`/graphiql`) et des tests automatisés `GraphQlTester`.

---

## 📁 Structure du Projet

```text
Tp15-cours2/
├── pom.xml
├── docs/images/
│   ├── 01-graphiql-comptes-mutations.png
│   └── 02-graphiql-transactions-stats.png
└── src/
    ├── main/
    │   ├── java/com/example/banque/
    │   │   ├── BanqueServiceApplication.java
    │   │   ├── dto/
    │   │   │   ├── CompteRequest.java
    │   │   │   └── TransactionRequest.java
    │   │   ├── entities/
    │   │   │   ├── Compte.java
    │   │   │   ├── Transaction.java
    │   │   │   ├── TypeCompte.java
    │   │   │   └── TypeTransaction.java
    │   │   ├── exception/
    │   │   │   └── GraphQLExceptionHandler.java
    │   │   ├── repositories/
    │   │   │   ├── CompteRepository.java
    │   │   │   └── TransactionRepository.java
    │   │   └── web/
    │   │       └── CompteControllerGraphQL.java
    │   └── resources/
    │       ├── application.properties
    │       └── graphql/schema.graphqls
    └── test/java/com/example/banque/
        └── CompteControllerGraphQLTest.java
```

---

## 📸 Captures & Exécution GraphiQL

### 1. Gestion des Comptes & Statistiques (`saveCompte`, `totalSolde`)
![GraphiQL Comptes](docs/images/01-graphiql-comptes-mutations.png)

### 2. Gestion des Transactions & Exceptions (`addTransaction`, `transactionStats`)
![GraphiQL Transactions](docs/images/02-graphiql-transactions-stats.png)

### 3. Exécution en direct : Console H2 & GraphiQL
![Console H2 Live](docs/images/03-h2-console-live.jpg)
![GraphiQL Live](docs/images/04-graphiql-live.png)

---![img.png](img.pn

## 🚀 Lancement & Tests

```bash
# Exécuter les tests automatisés GraphQlTester + H2
mvn test

# Démarrer le service GraphQL (port 8082)
mvn spring-boot:run
```

- **GraphiQL Playground :** [http://localhost:8082/graphiql](http://localhost:8082/graphiql)
- **Console H2 :** [http://localhost:8082/h2-console](http://localhost:8082/h2-console) (`jdbc:h2:mem:banque`, user `sa`, sans mot de passe)
