<div align="center">

<img src="src/main/resources/Image/Logo5.png" alt="Logo" width="110">

# Gestion des demandes d'accès aux ressources en eau

**Application de bureau pour suivre les demandes d'autorisation de creusement de puits et de captage d'eau**

*Réalisée en 2020 pour le Ministère de l'Équipement, du Transport, de la Logistique et de l'Eau (Safi, Maroc)*

![Java](https://img.shields.io/badge/Java-11%2B-ED8B00?logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-11-2B4067)
![SQLite](https://img.shields.io/badge/SQLite-003B57?logo=sqlite&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)
![iText](https://img.shields.io/badge/PDF-iText-6E9F3F)
![Trello](https://img.shields.io/badge/Gestion%20de%20projet-Trello-0052CC?logo=trello&logoColor=white)
![Statut](https://img.shields.io/badge/statut-livré%20(2020)-success)

</div>

---

## Sommaire

- [Contexte](#contexte)
- [Démo](#démo)
- [Fonctionnalités](#fonctionnalités)
- [Captures d'écran](#captures-décran)
- [Parcours d'une demande](#parcours-dune-demande)
- [Architecture technique](#architecture-technique)
- [Organisation du projet](#organisation-du-projet)
- [L'équipe](#léquipe)
- [Compiler et lancer l'application](#compiler-et-lancer-lapplication)
- [Crédits](#crédits)

---

## Contexte

Ce projet a été développé pendant l'**été 2020** (juillet à septembre, livraison finale en novembre) par une équipe de **trois étudiants**, dans le cadre d'un **stage au Ministère de l'Équipement, du Transport, de la Logistique et de l'Eau**, à Safi.

Au Maroc, creuser un puits ou pomper de l'eau dans la nappe demande une **autorisation**. Chaque demande passe par plusieurs étapes : dépôt du dossier, transmission à l'**Agence du Bassin Hydraulique de l'Oum Er-Rbia** (ABHOER, délégation d'El Jadida), **enquête publique**, procès-verbal de la commission, avis de l'agence, puis décision finale.

Avant l'application, ce suivi se faisait **sur papier**. Il était difficile de retrouver un dossier, de savoir où en était une demande, ou de consulter les pièces justificatives.

**Objectif :** donner aux agents du ministère un outil simple pour **enregistrer, rechercher, consulter et mettre à jour** les demandes, et ainsi mieux **gérer les ressources en eau** de la province.

> L'interface est en **arabe**, la langue de travail des agents qui utilisent l'application.

---

## Démo

### Vidéo

https://github.com/AimanMalkoun/Gestion-demande-ressources-eau/assets/60401321/0a0a09a9-a80c-44c6-9446-16ae1f041589

### Aperçu rapide

<div align="center">
  <img src="docs/images/demo.gif" alt="Aperçu animé des écrans de l'application" width="850">
</div>

---

## Fonctionnalités

| | Fonctionnalité | Détail |
|---|---|---|
| 🔐 | **Connexion sécurisée** | Accès protégé par mot de passe, modifiable depuis l'application, avec une clé de secours en cas d'oubli. |
| ➕ | **Nouveau dossier en 3 étapes** | Informations sur le **demandeur**, sur le **bien immobilier** (douar, commune, caïdat, cercle, province), puis sur le **point d'eau** (coordonnées X/Y, profondeur, débit, niveau de l'eau). |
| 📎 | **Pièces justificatives** | CIN, demande, attestation de possession, plan du terrain : en PDF ou en images. Les images sont converties en un seul PDF et enregistrées dans la base. |
| 🔎 | **Recherche et liste** | Liste de tous les dossiers, recherche par numéro (`n°/année`), chargement en arrière-plan avec indicateur de progression. |
| 👁️ | **Consultation** | Fiche complète d'un dossier, avec ouverture des pièces jointes en un clic. |
| ✏️ | **Suivi de la procédure** | Mise à jour de chaque champ : date d'envoi à l'ABHOER, début et fin de l'enquête publique, signature du PV, avis de la commission, avis de l'ABHOER, autorisation. |
| 🗑️ | **Suppression** | Clic droit ou touche `Suppr` sur un dossier, avec confirmation. |
| 💾 | **100 % local** | Base **SQLite** créée automatiquement au premier lancement. Aucun serveur ni connexion Internet nécessaire. |

---

## Captures d'écran

> Les données visibles sur les captures sont **fictives**.

<table>
  <tr>
    <td align="center"><img src="docs/images/01-connexion.png" alt="Connexion" width="420"><br><b>Connexion</b></td>
    <td align="center"><img src="docs/images/02-tableau-de-bord.png" alt="Tableau de bord" width="420"><br><b>Tableau de bord</b></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/images/03-demandeur.png" alt="Étape 1 : le demandeur" width="420"><br><b>Étape 1 : le demandeur</b></td>
    <td align="center"><img src="docs/images/04-immobilier.png" alt="Étape 2 : le bien immobilier" width="420"><br><b>Étape 2 : le bien immobilier</b></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/images/05-point-d-eau.png" alt="Étape 3 : le point d'eau" width="420"><br><b>Étape 3 : le point d'eau</b></td>
    <td align="center"><img src="docs/images/06-liste-des-dossiers.png" alt="Liste et recherche des dossiers" width="420"><br><b>Liste et recherche des dossiers</b></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/images/07-afficher-un-dossier.png" alt="Consultation d'un dossier" width="420"><br><b>Consultation d'un dossier</b></td>
    <td align="center"><img src="docs/images/08-modifier-un-dossier.png" alt="Suivi de la procédure" width="420"><br><b>Suivi de la procédure</b></td>
  </tr>
  <tr>
    <td align="center" colspan="2"><img src="docs/images/09-changer-mot-de-passe.png" alt="Changement du mot de passe" width="420"><br><b>Changement du mot de passe</b></td>
  </tr>
</table>

---

## Parcours d'une demande

Les étapes administratives que l'application permet de suivre, du dépôt à la décision :

```mermaid
flowchart LR
    A([Dépôt du dossier<br>par le demandeur]) --> B[Enregistrement<br>dans l'application]
    B --> C[Envoi du dossier<br>à l'ABHOER]
    C --> D[Enquête publique<br>début → fin]
    D --> E[Signature du PV<br>par la commission]
    E --> F{Avis de la<br>commission}
    F --> G[Envoi du PV<br>à l'ABHOER]
    G --> H{Avis de<br>l'ABHOER}
    H --> I([Autorisation])
```

---

## Architecture technique

```mermaid
flowchart TB
    subgraph UI["Interface (JavaFX + FXML + CSS)"]
        V1[Écrans FXML]
        V2[Contrôleurs Java]
    end
    subgraph Metier["Classes métier"]
        M1[Demandeur]
        M2[Immobilier]
        M3[PointDeau]
        M4[Dossier]
    end
    subgraph Donnees["Données"]
        D1[(SQLite<br>gestiondeamndeeau.sqlite)]
        D2[Pièces jointes<br>PDF stockés en BLOB]
    end
    V1 <--> V2
    V2 --> Metier
    Metier --> C[Connectivity<br>JDBC]
    C --> D1
    V2 --> P[iText<br>images → PDF] --> D2
    D2 --- D1
```

### Technologies

| Domaine | Outil |
|---|---|
| Langage | Java 11+ |
| Interface | JavaFX 11, FXML (conçu avec Scene Builder), CSS |
| Base de données | SQLite (JDBC `sqlite-jdbc`). MySQL a été utilisé au début du projet. |
| PDF | iText 5 (conversion des images scannées en PDF) |
| Fichiers | Apache Commons IO |
| Build | Maven (avec le wrapper `mvnw`) |
| Gestion de projet | Trello |
| Versionnement | Git et GitHub (une branche par développeur, fusions par pull request) |

### Structure du projet

```
Gestion-demande-ressources-eau/
├── pom.xml                       # Build Maven
├── mvnw / mvnw.cmd               # Maven wrapper (pas besoin d'installer Maven)
├── docs/images/                  # Captures d'écran du README
└── src/main/
    ├── java/
    │   ├── Main.java / Launcher.java      # Points d'entrée
    │   ├── *Controller.java               # Un contrôleur par écran
    │   ├── Classes/                       # Classes métier (Demandeur, Dossier, Immobilier…)
    │   ├── Connectivity/                  # Accès à la base SQLite
    │   ├── alerts/                        # Boîtes de dialogue
    │   └── pdfClasses/                    # Création de PDF avec iText
    └── resources/
        ├── Fxml/                          # Écrans de l'application
        ├── GestionDemandeEau/application.css
        ├── Image/                         # Logo et icônes
        └── Fonts/
```

---

## Organisation du projet

### Gestion de projet avec Trello

Le travail a été organisé avec **Trello**, en tableau **Kanban** : chaque fonctionnalité était une carte, assignée à un membre et déplacée de colonne en colonne (*À faire → En cours → Terminé*). Tout le monde voyait ainsi qui travaillait sur quoi et ce qu'il restait à faire.

### Rencontres avec le client

Nous avons rencontré **plusieurs fois** les agents du ministère, nos clients et futurs utilisateurs, tout au long du projet :

- **Au départ**, pour comprendre la procédure d'autorisation et recueillir les besoins ;
- **Pendant le développement**, pour présenter les écrans terminés et récolter leurs retours ;
- **À la fin**, pour valider l'application et la livrer.

### Coordination de l'équipe

- **Réunions en ligne** régulières pour faire le point, répartir les tâches et lever les blocages ;
- **Git et GitHub** : une branche par développeur, fusionnée dans `master` par pull request ;
- **Répartition par écrans** : chaque membre était responsable de plusieurs écrans, de l'interface FXML jusqu'à l'accès aux données.

---

## L'équipe

| Membre | Rôle |
|---|---|
| **Aiman Malkoun** ([@AimanMalkoun](https://github.com/AimanMalkoun)) | 🧭 **Chef d'équipe** : organisation du travail sur Trello, relation avec le client, architecture et développement |
| **Hassan Tazribine** ([@TazribineHassan](https://github.com/TazribineHassan)) | Développeur : base de données, connexion et mot de passe, animations |
| **Mohamed Matrouh** | Développeur : liste et recherche des dossiers, modification, suppression, style |

---

## Compiler et lancer l'application

### Prérequis

Seul **Java 11 ou plus récent (JDK)** est nécessaire. Il n'est pas utile d'installer Maven : le script `mvnw` le télécharge au premier lancement.

### Commandes

Dans le dossier du projet :

| Commande (Windows) | Ce qu'elle fait |
|---|---|
| `mvnw.cmd javafx:run` | Compile et lance l'application |
| `mvnw.cmd package` | Crée `target/gestion-demande-eau.jar`, avec toutes les bibliothèques incluses |
| `java -jar target/gestion-demande-eau.jar` | Lance l'application depuis le jar |

Sous Linux, macOS ou Git Bash, utilisez `./mvnw` au lieu de `mvnw.cmd`. Le jar produit ne fonctionne que sous Windows.

### Données

- Au premier lancement, l'application crée la base `src/SQLiteDB/gestiondeamndeeau.sqlite` et le dossier `src/tempFiles`, dans le dossier d'où elle est lancée.
- Le mot de passe par défaut est **`admin`**. Changez-le dès la première connexion.
- Ces dossiers contiennent des **données personnelles** : ils sont exclus de git.

### Eclipse

*File → Import → Maven → Existing Maven Projects*, puis choisissez le dossier du projet.

---

## Crédits

- Projet réalisé pour le **Ministère de l'Équipement, du Transport, de la Logistique et de l'Eau**, à Safi.
- Icônes : [srip](https://www.flaticon.com/authors/srip), [Freepik](https://www.flaticon.com/authors/freepik) et [DinosoftLabs](https://www.flaticon.com/authors/dinosoftlabs) sur [flaticon.com](https://www.flaticon.com).

<div align="center">

*Développé avec ☕ par Aiman Malkoun, Hassan Tazribine et Mohamed Matrouh, 2020*

</div>
