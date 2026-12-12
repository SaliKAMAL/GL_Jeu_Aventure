package jeu.controleur;

import java.util.Scanner;

import java.io.InputStream;
import java.util.Objects;
import jeu.modele.Direction;
import jeu.modele.EtatPartie;
import jeu.modele.Partie;
import jeu.vue.VueTextuelle;

public class ControleurJeu {

    private final Scanner scanner;
    private final Partie partie;
    private final VueTextuelle vue;

    public ControleurJeu(Partie partie, VueTextuelle vue) {
        this(partie, vue, System.in);
    }

    public ControleurJeu(
        Partie partie,
        VueTextuelle vue,
        InputStream entree
    ) {
        this.partie = Objects.requireNonNull(partie);
        this.vue = Objects.requireNonNull(vue);
        this.scanner = new Scanner(
            Objects.requireNonNull(entree)
        );
    }

    public void lancer() {

        vue.afficherMessage("Bienvenue dans le jeu d'aventure !");
        vue.afficherMessage("Tapez 'demarrer' pour commencer.");
        vue.afficherMessage("Tapez 'aide' pour les commandes.");

        while (true) {

            System.out.print("> ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String commande = scanner.nextLine().trim();

            if (commande.isEmpty()) {
                continue;
            }

            traiterCommande(commande);

            EtatPartie etat = partie.getEtat();

            if (etat == EtatPartie.GAGNEE
                || etat == EtatPartie.PERDUE
                || etat == EtatPartie.ABANDONNEE) {
                break;
            }
        }

        vue.afficherMessage("Fin du jeu.");
    }

    private void traiterCommande(String cmd) {

        if (partie.isDialogueEnCours()) {
            traiterDialogue(cmd);
            return;
        }

        String[] morceaux = cmd.split("\\s+", 2);

        String action = morceaux[0].toLowerCase();

        String argument = morceaux.length > 1
            ? morceaux[1].trim()
            : "";

        if (action.equals("aide")) {
            vue.afficherAide();
            return;
        }

        if (action.equals("demarrer")) {

            if (partie.getEtat() != EtatPartie.NON_DEMARREE) {
                vue.afficherMessage("Une partie est déjà en cours.");
                return;
            }

            partie.demarrer();
            return;
        }

        if (action.equals("quitter")) {
            partie.quitter();
            return;
        }

        if (partie.getEtat() != EtatPartie.EN_COURS) {
            vue.afficherMessage(
                "Commencez d'abord une partie avec 'demarrer'."
            );
            return;
        }

        switch (action) {

            case "aller":
                traiterDeplacement(argument);
                break;

            case "observer":
                vue.afficherObservation(partie);
                break;

            case "inventaire":
                vue.afficherInventaire(
                    partie.getJoueur().getInventaire()
                );
                break;

            case "ramasser":
                if (argument.isEmpty()) {
                    vue.afficherMessage(
                        "Utilisation : ramasser <objet>"
                    );
                } else {
                    partie.ramasserObjet(argument);
                }
                break;

            case "deposer":
                if (argument.isEmpty()) {
                    vue.afficherMessage(
                        "Utilisation : deposer <objet>"
                    );
                } else {
                    partie.deposerObjet(argument);
                }
                break;

            case "utiliser":
                if (argument.isEmpty()) {
                    vue.afficherMessage(
                        "Utilisation : utiliser <objet>"
                    );
                } else {
                    partie.utiliserObjet(argument);
                }
                break;

            case "interagir":
                partie.interagir();
                break;

            default:
                vue.afficherMessage(
                    "Commande inconnue. Tapez 'aide'."
                );
        }
    }

    private void traiterDeplacement(String argument) {

        Direction direction;

        switch (argument.toLowerCase()) {

            case "nord":
                direction = Direction.NORD;
                break;

            case "sud":
                direction = Direction.SUD;
                break;

            case "est":
                direction = Direction.EST;
                break;

            case "ouest":
                direction = Direction.OUEST;
                break;

            default:
                vue.afficherMessage(
                    "Direction invalide. Utilisez nord, sud, est ou ouest."
                );
                return;
        }

        partie.deplacerJoueur(direction);
    }

    private void traiterDialogue(String commande) {

        String choix = commande.trim();

        switch (choix) {

            case "1":
                partie.choisirCleInitiale(1);
                break;

            case "2":
                partie.choisirCleInitiale(2);
                break;

            case "3":
                partie.choisirCleInitiale(3);
                break;

            default:
                vue.afficherMessage(
                    "Choix invalide. Saisissez 1, 2 ou 3."
                );
        }
    }
}