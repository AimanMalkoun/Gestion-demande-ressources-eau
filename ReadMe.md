# Application pour la gestion des demandes d'accès aux ressources d'eau.
Cette application est réalise pour la Ministère de l'Equipement du Transport, de la Logistique, Safi

## Demo:


https://github.com/AimanMalkoun/Gestion-demande-ressources-eau/assets/60401321/0a0a09a9-a80c-44c6-9446-16ae1f041589



## Outils:

* Trello
* Java
* JavaFX
* SQL / MYSQL
* SQLite

## Compiler et lancer l'application

Il faut seulement Java 11 ou plus récent (JDK). Maven n'a pas besoin d'être installé : le script `mvnw` le télécharge la première fois.

Dans le dossier du projet :

| Commande (Windows) | Ce qu'elle fait |
|---|---|
| `mvnw.cmd javafx:run` | Compile et lance l'application |
| `mvnw.cmd package` | Crée `target/gestion-demande-eau.jar`, qui contient toutes les bibliothèques |
| `java -jar target/gestion-demande-eau.jar` | Lance l'application à partir du jar |

Sous Linux, macOS ou Git Bash, utiliser `./mvnw` au lieu de `mvnw.cmd`. Le jar fonctionne sous Windows uniquement.

### Données

* Au premier lancement, l'application crée la base de données `src/SQLiteDB/gestiondeamndeeau.sqlite` et le dossier `src/tempFiles` dans le dossier depuis lequel elle est lancée.
* Le mot de passe par défaut est `admin`. Changez-le depuis l'application.
* Ces dossiers contiennent des données personnelles : ils sont exclus de git.

### Eclipse

*File → Import → Maven → Existing Maven Projects*, puis choisir le dossier du projet.

