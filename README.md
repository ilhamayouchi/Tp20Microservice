# client-service (TP20 - Partie B)

## Prérequis
- JDK 17+
- Maven 3.9+ (ou ouvrir le projet dans IntelliJ / Eclipse / VS Code)
- MySQL démarré sur localhost:3306 (user root, mot de passe vide - modifiable dans application.yml)
- Serveur Eureka démarré sur http://localhost:8761 (Partie A du TP)

## Lancer
    mvn spring-boot:run

## Tester
    curl -X POST http://localhost:8081/api/client -H "Content-Type: application/json" -d '{"nom":"Ali","age":25}'
    curl http://localhost:8081/api/client
    curl http://localhost:8081/api/client/1
