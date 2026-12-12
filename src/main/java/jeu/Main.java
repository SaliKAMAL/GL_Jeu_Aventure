package jeu;

import jeu.controleur.ControleurJeu;
import jeu.modele.Partie;
import jeu.vue.VueTextuelle;

public class Main {

    public static void main(String[] args) {

        Partie partie = new Partie();

        VueTextuelle vue = new VueTextuelle();

        partie.ajouterObservateur(vue);

        ControleurJeu controleur =
            new ControleurJeu(partie, vue);

        controleur.lancer();
    }
}