# Jeu d'aventure

Projet universitaire réalisé dans le cadre du module de **Génie Logiciel (INFO5)**.

L'objectif est d'analyser, concevoir et implémenter un jeu d'aventure orienté objet en **Java**, avec **Maven**, en respectant l'architecture **Modèle–Vue–Contrôleur (MVC)**.

L'application propose une interface textuelle permettant au joueur d'explorer plusieurs salles, d'interagir avec son environnement et de progresser jusqu'à la découverte d'un trésor.

## 1. État d'avancement

La version textuelle du jeu est fonctionnelle.

Les principales fonctionnalités ont été implémentées et les deux parcours d'exploration ont été validés manuellement jusqu'à la victoire.

La dernière exécution complète des tests automatisés a donné :

- **54 tests JUnit exécutés**
- **0 échec**
- **0 erreur**
- **BUILD SUCCESS**

Le projet est actuellement en phase de vérification finale de la cohérence entre les diagrammes UML, le code source et la documentation.

## 2. Objectif du jeu

Le joueur explore un monde composé de quatre salles :

1. **Salle d'entrée** : point de départ et présence du personnage amical.
2. **Bibliothèque abandonnée** : exploration et récupération d'une clé.
3. **Donjon** : présence du personnage hostile et de l'objet d'étourdissement.
4. **Salle du trésor** : objectif final du jeu.

Le joueur doit récupérer les clés nécessaires, déverrouiller les portes et éviter le personnage hostile pour atteindre le trésor.

Lors du premier dialogue, le personnage amical propose une clé permettant de commencer l'exploration par la bibliothèque ou par le donjon.

Après avoir visité les deux salles, le joueur peut obtenir la clé finale auprès du personnage amical.

La partie est gagnée lorsque le joueur interagit avec le trésor.

Elle est perdue si le personnage hostile atteint la même position que le joueur.

## 3. Fonctionnalités implémentées

La version actuelle comprend :

- quatre salles créées manuellement ;
- des déplacements dans les quatre directions cardinales ;
- l'observation de l'environnement ;
- des portes verrouillées nécessitant des clés ;
- la possibilité de revenir dans les salles précédentes ;
- un inventaire limité à cinq objets ;
- le ramassage, le dépôt et l'utilisation d'objets ;
- un personnage amical proposant un choix de dialogue ;
- un personnage hostile poursuivant le joueur ;
- un objet permettant d'étourdir temporairement le personnage hostile ;
- des conditions de victoire, de défaite et d'abandon ;
- une interface textuelle ;
- une architecture MVC ;
- des tests automatisés avec JUnit.

### Principales règles

- Chaque porte est initialement verrouillée.
- Une porte déverrouillée reste définitivement accessible.
- Une clé est consommée après un déverrouillage réussi.
- Le joueur peut transporter au maximum cinq objets.
- Un objet déposé peut être récupéré ultérieurement.
- Le personnage hostile se déplace après chaque déplacement valide du joueur dans le donjon.
- Le contact avec le personnage hostile provoque une défaite immédiate.
- L'objet d'étourdissement est consommé immédiatement après utilisation et empêche le personnage hostile d'effectuer ses deux prochains déplacements.
- Le joueur doit interagir explicitement avec le trésor pour gagner.

## 4. Technologies et outils

| Technologie ou outil | Utilisation |
|---|---|
| Java | Développement orienté objet |
| Apache Maven | Compilation, exécution et gestion du projet |
| JUnit 5 | Tests automatisés |
| draw.io (diagrams.net) | Modélisation UML |
| Git | Gestion des versions |
| GitHub | Collaboration et centralisation du projet |

L'application ne nécessite aucune base de données.

## 5. Architecture MVC

L'application respecte l'architecture **Modèle–Vue–Contrôleur**.

### Modèle : `jeu.modele`

Le modèle regroupe les données et les règles métier du jeu.

Il contient notamment :

- `Partie`
- `Monde`
- `Salle`
- `Position`
- `Joueur`
- `PNJAmical`
- `PNJHostile`
- `Inventaire`
- `Objet`
- `Cle`
- `ObjetEtourdissement`
- `Porte`
- `Tresor`

Le modèle ne dépend pas de l'interface textuelle.

### Vue : `jeu.vue`

La classe `VueTextuelle` est responsable de l'affichage :

- des salles et de leurs grilles ;
- des descriptions ;
- des objets et de l'inventaire ;
- des messages d'interaction ;
- des conditions de victoire et de défaite.

Elle implémente l'interface `ObservateurModele`.

### Contrôleur : `jeu.controleur`

La classe `ControleurJeu` :

- lit les commandes saisies au clavier ;
- interprète les actions demandées ;
- appelle les méthodes correspondantes du modèle ;
- coordonne le déroulement des interactions.

### Communication MVC

Lorsqu'une commande modifie l'état du jeu :

1. Le contrôleur transmet l'action au modèle.
2. Le modèle applique les règles métier.
3. La classe `Partie` notifie les observateurs enregistrés.
4. La vue consulte l'état du modèle et actualise l'affichage.

Cette organisation permet d'ajouter ultérieurement une interface graphique sans modifier les règles métier.

## 6. Compilation et exécution

### Prérequis

- Java JDK 17 ou supérieur ;
- Apache Maven 3.8 ou supérieur ;
- un terminal en ligne de commande.

Vérifier les installations :

```bash
java -version
mvn -version
```

### Compilation

Depuis la racine du projet :

```bash
mvn clean compile
```

### Exécution

```bash
mvn exec:java -Dexec.mainClass=jeu.Main
```

### Tests automatisés

```bash
mvn clean test
```

La dernière exécution complète a validé 54 tests sans échec ni erreur.

Aucune base de données, aucun identifiant et aucun mot de passe ne sont nécessaires.

Pour les instructions officielles de compilation et d'exécution, consulter `readme.txt`.

## 7. Commandes du jeu

| Commande | Description |
|---|---|
| `demarrer` | Démarrer une partie |
| `aller nord` | Se déplacer vers le nord |
| `aller sud` | Se déplacer vers le sud |
| `aller est` | Se déplacer vers l'est |
| `aller ouest` | Se déplacer vers l'ouest |
| `observer` | Observer la salle actuelle |
| `inventaire` | Consulter l'inventaire |
| `ramasser <objet>` | Ramasser un objet |
| `deposer <objet>` | Déposer un objet |
| `utiliser <objet>` | Utiliser un objet |
| `interagir` | Interagir avec un élément adjacent |
| `aide` | Afficher l'aide |
| `quitter` | Quitter la partie |

### Exemple de début de partie

```text
demarrer
aller ouest
interagir
1
inventaire
```

Cet exemple permet de démarrer une partie, de parler au personnage amical, de choisir la clé de la bibliothèque et de consulter l'inventaire.

### Identifiants des objets

```text
cle_bibliotheque
cle_donjon
cle_tresor
etourdisseur
```

## 8. Organisation du projet

```text
GL_Jeu_Aventure/
├── README.md
├── readme.txt
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/
│   │       └── jeu/
│   │           ├── modele/
│   │           ├── vue/
│   │           ├── controleur/
│   │           └── Main.java
│   └── test/
│       └── java/
│           └── jeu/
└── rapport.pdf
```

Les documents de spécification et les diagrammes UML servent de références pour maintenir la cohérence entre l'analyse, la conception et l'implémentation.

## 9. Tests et validation

Les tests automatisés portent principalement sur :

- `InventaireTest` : capacité, ajout, recherche et suppression ;
- `PorteTest` : verrouillage, déverrouillage et destinations ;
- `PNJHostileTest` : poursuite, obstacles, étourdissement et collision ;
- `PartieTest` : progression, clés, victoire et abandon ;
- `ControleurJeuTest` : commandes et interactions.

Les deux parcours du jeu ont également été validés manuellement :

- Bibliothèque → Donjon → Trésor ;
- Donjon → Bibliothèque → Trésor.

Les scénarios de défaite par collision ont aussi été vérifiés.

## 10. Documentation et livrables

Le projet comprend une documentation d'analyse et de conception fondée sur UML.

Le rapport final `rapport.pdf` regroupe les quatre parties demandées :

1. **Analyse** : acteurs, cas d'utilisation, séquences système et classes d'analyse.
2. **Conception** : architecture MVC, classes logicielles, séquences de conception et états-transitions.
3. **Manuel utilisateur** : installation, commandes et règles du jeu.
4. **Bilan** : outils, organisation, difficultés, solutions et perspectives.

Le rendu Moodle sera fourni sous forme d'une archive `.zip` ou `.tar.gz` contenant :

- `rapport.pdf` ;
- `readme.txt` ;
- `pom.xml` ;
- les sources Java et les ressources nécessaires.

Le fichier `install_bd.sql` n'est pas nécessaire, car l'application n'utilise aucune base de données.

## 11. Améliorations possibles

Plusieurs fonctionnalités pourront être ajoutées ultérieurement :

- une interface graphique 2D ;
- de nouvelles salles ;
- la génération aléatoire de cartes ;
- plusieurs personnages hostiles ;
- des comportements de poursuite plus élaborés ;
- des dialogues plus complexes ;
- de nouveaux objets ;
- un mode chronométré ;
- la sauvegarde et le chargement d'une partie.

Ces fonctionnalités ne font pas partie de la version actuelle.

## 12. Équipe

Projet réalisé en binôme dans le cadre du module de Génie Logiciel (INFO5).

Les contributions portent sur l'analyse, la conception UML, l'implémentation Java, les tests et la documentation.

## 13. Licence

Projet réalisé dans un cadre universitaire.

Aucune licence de réutilisation n'est actuellement définie.
