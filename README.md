# 📝 Rapport Atelier – Application e-Commerce JSF / JPA

## 🧩 Introduction

L'objectif principal de cet atelier est de maîtriser l'API JPA (Java Persistence API) et le framework JSF (Jakarta Server Faces) à travers la mise en place d'une application web e-Commerce.
Ce projet permet de simuler le comportement d'un site d'achat en ligne, incluant la gestion des produits, du panier, des commandes, et des internautes (clients).

L'application repose sur une architecture MVC et exploite les technologies modernes de la plateforme Jakarta EE.
L'objectif est de comprendre comment intégrer JSF pour la couche présentation, JPA pour la persistance des données, et CDI pour l'injection de dépendances dans un environnement Java EE complet.

## ⚙️ Outils et Technologies Utilisées

| Outil / Technologie   | Description |
|-----------------------|-------------|
| IntelliJ IDEA         | IDE utilisé pour le développement |
| Maven                 | Gestionnaire de dépendances |
| WildFly               | Serveur d'applications Java EE |
| MySQL                 | Système de gestion de base de données |
| JSF 4.0               | Framework de présentation |
| JPA 3.0 / EclipseLink | Gestion de la persistance des entités |
| PrimeFaces            | Librairie de composants UI pour JSF |

## 🧱 Étapes de Réalisation

### 🔹 Étape 1 – Modélisation UML

Un diagramme de classes a été réalisé pour représenter les principales entités de l'application :

- Internaute
- Produit
- Panier
- LignePanier
- Commande

![Class Diagram](images/classDiagram.png)


### 🔹 Étape 2 – Création du projet Web

Le projet a été créé avec JSF, JPA, CDI, et EclipseLink intégrés.
Une connexion à la base de données MySQL a été établie via le fichier `persistence.xml`.

### 🔹 Étape 3 – Couche Modèle (Entités JPA)

Les entités principales du modèle de données sont les suivantes :

#### 🧍‍♂️ Internaute
```java
@Entity
@Table(name = "internaute")
public class Internaute {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String email;
    private String password;

    @OneToOne(mappedBy = "internaute", cascade = CascadeType.ALL)
    private Panier panier;

    @OneToMany(mappedBy = "internaute", cascade = CascadeType.ALL)
    private List<Commande> listCommandes;
}
```

#### 🛒 Panier
```java
@Entity
@Table(name = "panier")
public class Panier {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String dateCreation;
    private Double total;

    @OneToOne
    @JoinColumn(name = "id_internaute")
    private Internaute internaute;

    @OneToMany(mappedBy = "panier", cascade = CascadeType.ALL)
    private List<LignePanier> lignesPanier;
}
```

#### 📦 Produit
```java
@Entity
@Table(name = "produit")
public class Produit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private Double prix;
    private String description;
    private Integer stock;
}
```

#### 🧾 LignePanier
```java
@Entity
@Table(name = "ligne_panier")
public class LignePanier {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer quantite;
    private Double sousTotal;

    @ManyToOne
    @JoinColumn(name = "id_panier")
    private Panier panier;

    @ManyToOne
    @JoinColumn(name = "id_produit")
    private Produit produit;
}
```

#### 💰 Commande
```java
@Entity
@Table(name = "commande")
public class Commande {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String dateCommande;
    private Double total;
    private String statut;

    @ManyToOne
    @JoinColumn(name = "id_internaute")
    private Internaute internaute;
}
```

### 🔹 Étape 4 – Génération de la Base de Données

Grâce aux annotations JPA et à la configuration du `persistence.xml`, la base de données a été générée automatiquement au démarrage de l'application sur MySQL.

📊 **Schéma de la base de données :**

![Schéma BDD](images/schemaDB.png)
## 🖥️ Interface Utilisateur (JSF + PrimeFaces)


Les pages JSF utilisent **PrimeFaces** pour offrir une interface moderne, réactive et agréable à utiliser.  
Chaque page illustre une partie fonctionnelle du site e-commerce.

| Page | Description | Capture                                |
|------|--------------|----------------------------------------|
| **Page d’inscription** | Permet la création d’un nouveau compte internaute. | ![Register](images/register.png)       |
| **Page de connexion** | Authentifie l’utilisateur pour accéder à son espace. | ![Login](images/login.png)             |
| **Page Produits** | Affiche la liste des produits disponibles à l’achat. | ![Produits](images/listProduits.png)   |
| **Page Panier** | Permet de visualiser, modifier et valider les articles ajoutés. | ![Panier](images/panier.png)           |
| **Page Commandes** | Présente l’historique des commandes effectuées par l’utilisateur. | ![Commandes](images/listCommandes.png) |

## 🧠 Fonctionnalités Principales

✅ Inscription / Connexion / Déconnexion d'un internaute.

🛍️ Consultation des produits depuis la base de données.

🛒 Ajout / Suppression d'un produit dans le panier.

💳 Confirmation et enregistrement d'une commande.

💾 Persistance des données via JPA et EclipseLink.

🎨 Interface utilisateur dynamique grâce à PrimeFaces

## 🏁 Conclusion

Cet atelier a permis de mettre en œuvre un **mini site e-Commerce complet** basé sur **JSF** et **JPA**, démontrant la puissance de ces technologies Java EE pour le développement web.

Les principaux apprentissages et réalisations incluent :
- Compréhension et mise en œuvre de la **persistance des données avec JPA**.
- Gestion des **entités et relations** (`OneToMany`, `ManyToOne`, `OneToOne`) entre Internaute, Panier, Commande et Produit.
- Intégration de **PrimeFaces** pour améliorer l’interface utilisateur et rendre les pages interactives.
- Gestion complète du **cycle de vie utilisateur** : inscription, connexion, ajout au panier, validation des commandes.
- Application concrète de l’architecture **3-tier** (Présentation / Métier / Persistance) dans un projet Java EE.

Cet exercice a renforcé la compréhension des concepts de **JSF**, **JPA** et du développement web en Java EE, tout en permettant de créer une application fonctionnelle et interactive.
