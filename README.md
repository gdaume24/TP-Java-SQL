# Gestionnaire Bibliothèque Livre Java

Application console Java/Maven pour gérer une petite bibliothèque avec une base SQL Server.

## Fonctionnalités

- Ajouter un livre avec titre, auteur, ISBN, année de publication et genre.
- Consulter tous les livres enregistrés.
- Rechercher un livre par titre.
- Modifier les informations d’un livre existant.
- Supprimer un livre par son identifiant.

## Stack technique

- Java 8+
- Maven
- SQL Server
- Driver JDBC Microsoft SQL Server (`mssql-jdbc`)

## Configuration de la base de données

L’application lit les paramètres de connexion depuis des variables d’environnement :

```bash
export DB_URL="jdbc:sqlserver://localhost:1433;databaseName=BibliothequeDB;encrypt=true;trustServerCertificate=true"
export DB_USERNAME="SA"
export DB_PASSWORD="votre_mot_de_passe"
```

Table attendue :

```sql
CREATE TABLE Livres (
    id INT IDENTITY(1,1) PRIMARY KEY,
    titre VARCHAR(255) NOT NULL,
    auteur VARCHAR(255) NOT NULL,
    isbn VARCHAR(50) NOT NULL UNIQUE,
    annee_publication INT NOT NULL,
    genre VARCHAR(100) NOT NULL
);
```

## Lancer le projet

Compiler et tester :

```bash
mvn test
```

Lancer l’application :

```bash
mvn exec:java
```

L’application peut aussi être lancée depuis un IDE Java en exécutant la classe `com.tp2.Main`.

## Résumé

Ce projet est un gestionnaire de livres en ligne de commande. Il sert de TP Java/SQL : l’utilisateur choisit une action dans un menu, puis l’application effectue les opérations CRUD correspondantes dans la table `Livres` via JDBC.
