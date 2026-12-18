====================================================================
Projet de Génie Logiciel (INFO5) — Jeu d'aventures
Instructions de compilation et d'exécution
====================================================================

1. Présentation
---------------
Application de jeu d'aventures développée en Java avec Maven selon
une architecture Modèle-Vue-Contrôleur (MVC) :
- Modèle     : données du monde (salles, joueur, PNJ, objets, règles) ;
- Vue        : traitement des sorties (affichage textuel dans le terminal) ;
- Contrôleur : traitement des entrées (lecture et interprétation des commandes).

2. Prérequis nécessaires
------------------------
- Java (JDK 17 ou supérieur)
- Apache Maven (3.8 ou supérieur)
- Un terminal en ligne de commande

Pour vérifier votre installation :
  java -version
  mvn -version

3. Données et configuration
---------------------------
- Aucune base de données n'est utilisée.
- Aucun identifiant, mot de passe ou fichier de configuration externe
  n'est requis.
- Les quatre salles, les personnages, les portes, les objets et le
  trésor sont créés automatiquement au démarrage de l'application.

4. Compilation du projet
------------------------
Ouvrez un terminal à la racine du projet (dossier contenant pom.xml),
puis exécutez :

  mvn clean compile

5. Lancement de l'application
-----------------------------
Depuis la racine du projet, lancez l'application avec :

  mvn exec:java

Une fois l'application lancée :
- saisissez "demarrer" pour commencer une partie ;
- saisissez "aide" à tout moment pour afficher la liste des commandes ;
- saisissez "quitter" pour arrêter l'application.

Pour le détail complet des règles et des commandes, veuillez consulter
la Partie C (Manuel utilisateur) dans le fichier rapport.pdf.
