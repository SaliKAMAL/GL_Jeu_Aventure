package jeu.modele;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PorteTest {

    private Salle entree;
    private Salle bibliotheque;
    private Porte porte;

    @BeforeEach
    void initialiser() {

        entree = new Salle(
            "Salle d'entrée",
            "Salle de départ",
            7,
            7
        );

        bibliotheque = new Salle(
            "Bibliothèque",
            "Salle d'exploration",
            7,
            7
        );

        porte = new Porte(
            entree,
            new Position(0, 3),
            new Position(1, 3),

            bibliotheque,
            new Position(6, 3),
            new Position(5, 3),

            "cle_bibliotheque"
        );
    }

    @Test
    void porteInitialementVerrouillee() {

        assertTrue(porte.estVerrouillee());

        assertEquals(
            EtatPorte.VERROUILLEE,
            porte.getEtat()
        );
    }

    @Test
    void deverrouillerPorte() {

        porte.deverrouiller();

        assertFalse(porte.estVerrouillee());

        assertEquals(
            EtatPorte.DEVERROUILLEE,
            porte.getEtat()
        );
    }

    @Test
    void porteResteDeverrouillee() {

        porte.deverrouiller();
        porte.deverrouiller();

        assertEquals(
            EtatPorte.DEVERROUILLEE,
            porte.getEtat()
        );
    }

    @Test
    void verifierCodeCle() {

        assertEquals(
            "cle_bibliotheque",
            porte.getCodeCle()
        );
    }

    @Test
    void destinationDepuisEntree() {

        assertSame(
            bibliotheque,
            porte.getDestination(entree)
        );
    }

    @Test
    void destinationDepuisBibliotheque() {

        assertSame(
            entree,
            porte.getDestination(bibliotheque)
        );
    }

    @Test
    void destinationSalleInconnue() {

        Salle inconnue = new Salle(
            "Salle inconnue",
            "Salle non reliée",
            5,
            5
        );

        assertNull(
            porte.getDestination(inconnue)
        );
    }

    @Test
    void verifierPositionPorteDansChaqueSalle() {

        assertEquals(
            new Position(0, 3),
            porte.getPositionDans(entree)
        );

        assertEquals(
            new Position(6, 3),
            porte.getPositionDans(bibliotheque)
        );
    }

    @Test
    void verifierPositionsApparition() {

        assertEquals(
            new Position(5, 3),
            porte.getSpawnDepuis(entree)
        );

        assertEquals(
            new Position(1, 3),
            porte.getSpawnDepuis(bibliotheque)
        );
    }

    @Test
    void salleInconnueNePossedePasDePosition() {

        Salle inconnue = new Salle(
            "Inconnue",
            "Description",
            5,
            5
        );

        assertNull(porte.getPositionDans(inconnue));

        assertNull(porte.getSpawnDepuis(inconnue));
    }
}