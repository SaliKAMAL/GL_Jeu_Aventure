package jeu.modele;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PNJHostileTest {

    private Salle salle;
    private PNJHostile ennemi;

    @BeforeEach
    void initialiser() {
        salle = new Salle(
            "Salle de test",
            "Salle utilisée pour tester le PNJ hostile",
            7,
            7
        );

        ennemi = new PNJHostile(new Position(3, 3));
        salle.setPnjHostile(ennemi);
    }

    @Test
    void poursuivreJoueurVersEst() {
        ennemi.deplacer(new Position(5, 3), salle);

        assertEquals(
            new Position(4, 3),
            ennemi.getPosition()
        );
    }

    @Test
    void poursuivreJoueurVersNord() {
        ennemi.deplacer(new Position(3, 1), salle);

        assertEquals(
            new Position(3, 2),
            ennemi.getPosition()
        );
    }

    @Test
    void poursuivreJoueurSurAxeDominant() {
        ennemi.deplacer(new Position(6, 2), salle);

        assertEquals(
            new Position(4, 3),
            ennemi.getPosition()
        );
    }

    @Test
    void contournerObstacleParAxeSecondaire() {
        salle.ajouterMur(new Position(4, 3));

        ennemi.deplacer(new Position(5, 2), salle);

        assertEquals(
            new Position(3, 2),
            ennemi.getPosition()
        );
    }

    @Test
    void resterImmobileSiDirectionsBloquees() {
        salle.ajouterMur(new Position(4, 3));
        salle.ajouterMur(new Position(3, 2));

        ennemi.deplacer(new Position(5, 2), salle);

        assertEquals(
            new Position(3, 3),
            ennemi.getPosition()
        );
    }

    @Test
    void respecterLimitesSalle() {
        ennemi.setPosition(new Position(0, 0));

        ennemi.deplacer(new Position(-2, 0), salle);

        assertEquals(
            new Position(0, 0),
            ennemi.getPosition()
        );
    }

    @Test
    void nePasTraverserPorte() {
        Salle autreSalle = new Salle(
            "Autre salle",
            "Salle reliée",
            7,
            7
        );

        Porte porte = new Porte(
            salle,
            new Position(4, 3),
            new Position(3, 3),
            autreSalle,
            new Position(0, 3),
            new Position(1, 3),
            "cle_test"
        );

        salle.ajouterPorte(porte);
        porte.deverrouiller();

        ennemi.deplacer(new Position(5, 3), salle);

        assertEquals(
            new Position(3, 3),
            ennemi.getPosition()
        );
    }

    @Test
    void etourdissementBloqueDeuxDeplacements() {
        ennemi.activerEtourdissement(2);

        assertTrue(ennemi.estEtourdi());

        ennemi.deplacer(new Position(5, 3), salle);
        assertEquals(new Position(3, 3), ennemi.getPosition());
        assertTrue(ennemi.estEtourdi());

        ennemi.deplacer(new Position(5, 3), salle);
        assertEquals(new Position(3, 3), ennemi.getPosition());
        assertFalse(ennemi.estEtourdi());

        ennemi.deplacer(new Position(5, 3), salle);
        assertEquals(new Position(4, 3), ennemi.getPosition());
    }

    @Test
    void collisionLorsquePositionsIdentiques() {
        assertTrue(
            ennemi.toucheJoueur(new Position(3, 3))
        );
    }

    @Test
    void aucuneCollisionSiPositionsDifferentes() {
        assertFalse(
            ennemi.toucheJoueur(new Position(4, 3))
        );
    }

    @Test
    void reinitialiserPositionInitiale() {
        ennemi.deplacer(new Position(5, 3), salle);

        assertEquals(
            new Position(4, 3),
            ennemi.getPosition()
        );

        ennemi.reinitialiserPosition();

        assertEquals(
            new Position(3, 3),
            ennemi.getPosition()
        );
    }

    @Test
    void ignorerCibleNull() {
        ennemi.deplacer(null, salle);

        assertEquals(
            new Position(3, 3),
            ennemi.getPosition()
        );
    }

    @Test
    void ignorerSalleNull() {
        ennemi.deplacer(new Position(5, 3), null);

        assertEquals(
            new Position(3, 3),
            ennemi.getPosition()
        );
    }
}