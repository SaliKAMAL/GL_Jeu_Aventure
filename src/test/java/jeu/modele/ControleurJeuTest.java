package jeu.controleur;

import jeu.modele.*;
import jeu.vue.VueTextuelle;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ControleurJeuTest {

    private Partie executerCommandes(String commandes) {

        Partie partie = new Partie();
        VueTextuelle vue = new VueTextuelle();

        byte[] donnees = commandes.getBytes(
            StandardCharsets.UTF_8
        );

        ByteArrayInputStream entree =
            new ByteArrayInputStream(donnees);

        ControleurJeu controleur =
            new ControleurJeu(partie, vue, entree);

        controleur.lancer();

        return partie;
    }

    @Test
    void demarrerPartie() {

        Partie partie = executerCommandes(
            "demarrer\n"
        );

        assertEquals(
            EtatPartie.EN_COURS,
            partie.getEtat()
        );

        assertEquals(
            new Position(3, 3),
            partie.getJoueur().getPosition()
        );
    }

    @Test
    void deplacerJoueurVersOuest() {

        Partie partie = executerCommandes(
            "demarrer\n"
            + "aller ouest\n"
        );

        assertEquals(
            new Position(2, 3),
            partie.getJoueur().getPosition()
        );
    }

    @Test
    void commandeInconnueNeModifiePasPosition() {

        Partie partie = executerCommandes(
            "demarrer\n"
            + "commande_inconnue\n"
        );

        assertEquals(
            new Position(3, 3),
            partie.getJoueur().getPosition()
        );

        assertEquals(
            EtatPartie.EN_COURS,
            partie.getEtat()
        );
    }

    @Test
    void directionInvalideNeDeplacePasJoueur() {

        Partie partie = executerCommandes(
            "demarrer\n"
            + "aller diagonale\n"
        );

        assertEquals(
            new Position(3, 3),
            partie.getJoueur().getPosition()
        );
    }

    @Test
    void choisirCleBibliotheque() {

        Partie partie = executerCommandes(
            "demarrer\n"
            + "aller ouest\n"
            + "interagir\n"
            + "1\n"
        );

        assertNotNull(
            partie.getJoueur()
                .getInventaire()
                .rechercher("cle_bibliotheque")
        );

        assertFalse(partie.isDialogueEnCours());
    }

    @Test
    void choisirCleDonjon() {

        Partie partie = executerCommandes(
            "demarrer\n"
            + "aller ouest\n"
            + "interagir\n"
            + "2\n"
        );

        assertNotNull(
            partie.getJoueur()
                .getInventaire()
                .rechercher("cle_donjon")
        );
    }

    @Test
    void quitterDialogueSansCle() {

        Partie partie = executerCommandes(
            "demarrer\n"
            + "aller ouest\n"
            + "interagir\n"
            + "3\n"
        );

        assertFalse(partie.isDialogueEnCours());

        assertTrue(
            partie.getJoueur()
                .getInventaire()
                .getObjets()
                .isEmpty()
        );
    }

    @Test
    void quitterPartie() {

        Partie partie = executerCommandes(
            "demarrer\n"
            + "quitter\n"
        );

        assertEquals(
            EtatPartie.ABANDONNEE,
            partie.getEtat()
        );
    }

    @Test
    void aideNeModifiePasEtat() {

        Partie partie = executerCommandes(
            "demarrer\n"
            + "aide\n"
        );

        assertEquals(
            EtatPartie.EN_COURS,
            partie.getEtat()
        );

        assertEquals(
            new Position(3, 3),
            partie.getJoueur().getPosition()
        );
    }

    @Test
    void inventaireNeModifiePasEtat() {

        Partie partie = executerCommandes(
            "demarrer\n"
            + "inventaire\n"
        );

        assertEquals(
            EtatPartie.EN_COURS,
            partie.getEtat()
        );

        assertTrue(
            partie.getJoueur()
                .getInventaire()
                .getObjets()
                .isEmpty()
        );
    }
}