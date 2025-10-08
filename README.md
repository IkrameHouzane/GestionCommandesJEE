# Application web basée sur MVC2 et Standards JEE

## 1. Aperçu du Projet

Ce projet est une application web Java EE conçue pour la gestion des commandes, des clients et des produits. Elle offre des fonctionnalités CRUD (Créer, Lire, Mettre à jour, Supprimer) de base pour chaque entité, le tout présenté dans une interface web simple.

L'application est développée en suivant une architecture en couches pour une meilleure organisation du code, une maintenance facilitée et une séparation claire des responsabilités.

## 2. Architecture Technique - Modèle-Vue-Contrôleur (MVC)

Le projet est développé en suivant le pattern architectural **Modèle-Vue-Contrôleur (MVC)**, une approche standard pour les applications web qui favorise la séparation des préoccupations, la modularité et la maintenabilité.

### 2.1. Le Modèle (Model)

Le Modèle représente la logique métier de l'application, les données et les règles pour manipuler ces données. Il est indépendant de l'interface utilisateur.

-   **Entités (`ma.fstt.entities`)** : Ce sont des objets POJO (Plain Old Java Objects) qui représentent les données de l'application (ex: `Client`, `Produit`, `Commande`, `LigneCommande`). Elles définissent la structure des informations manipulées.
-   **Couche d'Accès aux Données (DAO - `ma.fstt.dao`)** : Le pattern **Data Access Object (DAO)** est utilisé pour isoler la logique de persistance des données.
    -   Les interfaces (`IClientDao`, `IProduitDao`, `ICommandeDao`, `ILigneCommandeDao`) définissent les contrats pour les opérations CRUD (Créer, Lire, Mettre à jour, Supprimer) sur les entités.
    -   Les implémentations (`ClientDaoImpl`, `ProduitDaoImpl`, `CommandeDaoImpl`, `LigneCommandeDaoImpl`) contiennent la logique concrète d'interaction avec la base de données via JDBC.
    -   **Stratégie de Connexion** : Pour la connexion à la base de données, une **DataSource JNDI (Java Naming and Directory Interface)** est utilisée (`ma.fstt.dao.utils.DatabaseConnection`). Cette approche avancée externalise la configuration de la connexion vers le serveur d'applications (comme WildFly), améliorant la portabilité, la sécurité et la gestion des environnements en évitant de coder en dur les informations sensibles.
-   **Couche Service (`ma.fstt.service`)** : Bien que les interfaces DAO soient nommées "service" dans ce projet, elles agissent comme des contrats pour la couche d'accès aux données, faisant partie intégrante du Modèle en définissant les opérations disponibles sur les données.

### 2.2. La Vue (View)

La Vue est responsable de la présentation des données à l'utilisateur. Elle ne contient aucune logique métier et se contente d'afficher les informations fournies par le Contrôleur.

-   **Pages JSP (JavaServer Pages)** : Utilisées pour générer dynamiquement le contenu HTML des pages web.
-   **JSTL (Jakarta Standard Tag Library)** : Simplifie le développement des JSPs en fournissant des balises personnalisées pour des tâches courantes (boucles, conditions, formatage).
-   **Emplacement des Vues** : Tous les fichiers JSP (à l'exception de `index.jsp` qui sert de point d'entrée principal) sont placés dans le dossier `src/main/webapp/WEB-INF/views/`. Cette pratique est une mesure de sécurité essentielle, empêchant l'accès direct aux JSPs et garantissant que toutes les requêtes passent par un Contrôleur.
-   **CSS** : Le fichier `style.css` assure la mise en forme et l'esthétique de l'interface utilisateur.

### 2.3. Le Contrôleur (Controller)

Le Contrôleur reçoit les requêtes des utilisateurs, interagit avec le Modèle pour traiter la demande, puis sélectionne la Vue appropriée pour afficher le résultat.

-   **Servlets Java (`ma.fstt.web`)** : Des classes comme `ClientServlet`, `ProduitServlet`, `CommandeServlet`, et `LigneCommandeServlet` agissent comme des contrôleurs.
    -   Elles interceptent les requêtes HTTP (GET, POST) via des annotations `@WebServlet`.
    -   Elles analysent les paramètres de la requête pour déterminer l'action à effectuer (ex: `list`, `new`, `edit`, `delete`, `insert`, `update`).
    -   Elles interagissent avec la couche DAO (le Modèle) pour récupérer ou modifier les données.
    -   Elles préparent les données nécessaires et les transmettent à la Vue via l'objet `HttpServletRequest`.
    -   Elles utilisent `RequestDispatcher` pour transférer le contrôle à la JSP appropriée, qui se chargera de l'affichage.
-   **CDI (Contexts and Dependency Injection)** : L'annotation `@Inject` est utilisée dans les Servlets pour injecter automatiquement les implémentations des interfaces DAO (ex: `@Inject private IClientDao clientDao;`), favorisant un code découplé et facile à tester.

## 3. Structure du Projet

Voici un aperçu de l'organisation des fichiers et dossiers clés du projet :

```text
GestionCommandesJEE/
├── pom.xml                 # Fichier de configuration Maven
└── src/
    └── main/
        ├── java/
        │   └── ma/
        │       └── fstt/
        │           ├── dao/          # Couche d'accès aux données (DAO)
        │           ├── entities/     # Classes représentant les objets métier
        │           ├── service/      # Interfaces des services/DAO
        │           └── web/          # Contrôleurs (Servlets)
        └── webapp/
            ├── index.jsp         # Point d'entrée principal
            ├── css/              # Feuilles de style
            └── WEB-INF/
                ├── web.xml       # Descripteur de déploiement
                └── views/        # Contient toutes les pages JSP
                    └── *.jsp
```

## 4. Outils et Technologies

| Catégorie               | Technologie/Outil                          | Rôle                                                                           |
|-------------------------|--------------------------------------------|--------------------------------------------------------------------------------|
| **IDE**                 | IntelliJ IDEA                              | Environnement de développement pour l'écriture, le débogage et le déploiement. |
| **Modèle**              | JavaBeans + DAO                            | Logique métier et accès données.                                               |
| **Serveur d'App.**      | WildFly  37.0.1                            | Conteneur web pour exécuter les Servlets et les JSPs.                          |
| **API Web**             | Jakarta Servlet 6.1                        | Gestion des requêtes et des réponses HTTP.                                     |
| **Vues**                | Jakarta Server Pages (JSP) & JSTL 3.0      | Génération de l'interface utilisateur web dynamique.                           |
| **Base de Données**     | MySQL (via `mysql-connector-j`)            | Système de gestion de base de données relationnelle.                           |
| **Gestion Dépendances** | Apache Maven                               | Automatisation du build et gestion des bibliothèques du projet.                |
| **Connexion BD**        | JDBC via JNDI DataSource (`java:/MySqlDS`) | Connexion à la base de données gérée par le serveur d'application.             |
| **Injection**           | CDI(Weld)                                  | Découplage et Injection `@Inject`.                                             |

## 5. Base de données

1. **Diagramme de Classes UML** :

   ![img.png](img.png)

2. **Schéma de Base de Données** :
        - Nom de la base : gestion_commandes 
 ```bash 
     Script SQL Complet:
     -- Table CLIENT
     CREATE TABLE client (
     id_client INT AUTO_INCREMENT PRIMARY KEY,
     nom VARCHAR(100) NOT NULL,
     email VARCHAR(150) NOT NULL,
     adresse VARCHAR(255)
     );

     -- Table PRODUIT
     CREATE TABLE produit (
     id_produit INT AUTO_INCREMENT PRIMARY KEY,
     nom VARCHAR(100) NOT NULL,
     prix DECIMAL(10,2) NOT NULL,
     stock INT DEFAULT 0
     );

     -- Table COMMANDE
     CREATE TABLE commande (
     id_commande INT AUTO_INCREMENT PRIMARY KEY,
     date_commande DATE NOT NULL,
     id_client INT NOT NULL,
     FOREIGN KEY (id_client) REFERENCES client(id_client)
     ON DELETE CASCADE
     ON UPDATE CASCADE
      );

     -- Table LIGNE DE COMMANDE
     CREATE TABLE ligne_commande (
     id_ligne INT AUTO_INCREMENT PRIMARY KEY,
     id_commande INT NOT NULL,
     id_produit INT NOT NULL,
     quantite INT NOT NULL,
     prix_total DECIMAL(10,2) NOT NULL,
     FOREIGN KEY (id_commande) REFERENCES commande(id_commande)
     ON DELETE CASCADE
     ON UPDATE CASCADE,
     FOREIGN KEY (id_produit) REFERENCES produit(id_produit)
     ON DELETE CASCADE
     ON UPDATE CASCADE
     );

   ```


3. **DataSource JNDI** :
   - Configuration d’une ressource `DataSource` sur le serveur d'applications.
   - Le nom JNDI de la ressource doit bien correspondre à celui utilisé dans le code : `java:/MySqlDS`.
   

   ![Datasource.PNG](Datasource.PNG)


### 6. Captures d'écran de l'Application

Voici quelques captures d'écran illustrant l'interface et le fonctionnement de l'application. 

-   **Tableau de Bord Principal**
    ![img_1.png](img_1.png)


-   **Liste des Clients**
    ![img_2.png](img_2.png)


-   **Formulaire d'Ajout des Clients**
    ![img_3.png](img_3.png)

  
- **Vérification des Données en Base de Données**
     ![img_4.png](img_4.png)

### 7. Conclusion :
   - Ce projet m’a permis de comprendre concrètement comment fonctionne une application web en Java EE en suivant le modèle MVC2.
     J’ai appris à structurer une application en séparant les entités, les DAO, les servlets et les JSP, tout en assurant la communication avec une base de données MySQL.
     Grâce à ce travail, j’ai renforcé mes compétences en programmation orientée objet, en connexion JDBC, en injection de dépendances, et en gestion de projets Maven.

