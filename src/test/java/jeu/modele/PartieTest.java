package jeu.modele;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PartieTest {

    private Partie partie;

    @BeforeEach
    void initialiser() {
        partie = new Partie();
        partie.demarrer();
    }

    private void deplacer(Direction direction, int fois) {
        for (int i = 0; i < fois; i++) {
            assertTrue(
                partie.deplacerJoueur(direction),
                "Déplacement impossible à l'étape " + (i + 1)
                    + " vers " + direction
            );
        }
    }

    private void choisirPremiereCle(int choix) {
        deplacer(Direction.OUEST, 1);

        assertTrue(partie.interagir());
        assertTrue(partie.isDialogueEnCours());

        assertTrue(partie.choisirCleInitiale(choix));
        assertFalse(partie.isDialogueEnCours());
    }

    private void entrerBibliotheque() {
        // Depuis la salle d'entrée, position (2,3).
        deplacer(Direction.OUEST, 1);

        assertTrue(partie.interagir());

        deplacer(Direction.OUEST, 1);

        assertEquals(
            "Bibliothèque abandonnée",
            partie.getSalleActuelle().getNom()
        );
    }

    private void recupererCleDonjon() {
        // Apparition dans la bibliothèque : (5,3).
        deplacer(Direction.OUEST, 3);
        deplacer(Direction.NORD, 2);
        deplacer(Direction.OUEST, 1);

        assertTrue(partie.ramasserObjet("cle_donjon"));

        assertNotNull(
            partie.getJoueur()
                .getInventaire()
                .rechercher("cle_donjon")
        );
    }

    private void retournerDepuisBibliotheque() {
        // Depuis (1,1), revenir vers la porte est.
        deplacer(Direction.EST, 1);
        deplacer(Direction.SUD, 2);
        deplacer(Direction.EST, 4);

        assertEquals(
            "Salle d'entrée",
            partie.getSalleActuelle().getNom()
        );
    }

    private void entrerDonjonDepuisEntreeOuest() {
        // Depuis (1,3).
        deplacer(Direction.EST, 4);

        assertTrue(partie.interagir());

        deplacer(Direction.EST, 1);

        assertEquals(
            "Donjon",
            partie.getSalleActuelle().getNom()
        );
    }

    private void retournerDepuisDonjon() {
        // Depuis le point d'apparition (1,3).
        deplacer(Direction.OUEST, 1);

        assertEquals(
            "Salle d'entrée",
            partie.getSalleActuelle().getNom()
        );
    }

    private void recevoirCleTresorDepuisEntreeEst() {
        // Depuis (5,3), rejoindre une case adjacente au PNJ (2,2).
        deplacer(Direction.OUEST, 3);

        assertTrue(partie.interagir());

        assertNotNull(
            partie.getJoueur()
                .getInventaire()
                .rechercher("cle_tresor")
        );
    }

    private void gagnerDepuisPositionDeuxTrois() {
        // Depuis (2,3), rejoindre (3,1) sans traverser le PNJ.
        deplacer(Direction.EST, 1);
        deplacer(Direction.NORD, 2);

        assertTrue(partie.interagir());

        deplacer(Direction.NORD, 1);

        assertEquals(
            "Salle du trésor",
            partie.getSalleActuelle().getNom()
        );

        deplacer(Direction.NORD, 1);

        assertTrue(partie.interagir());

        assertEquals(
            EtatPartie.GAGNEE,
            partie.getEtat()
        );
    }

    @Test
    void demarrerPartieInitialiseLeJeu() {
        assertEquals(EtatPartie.EN_COURS, partie.getEtat());

        assertEquals(
            "Salle d'entrée",
            partie.getSalleActuelle().getNom()
        );

        assertEquals(
            new Position(3, 3),
            partie.getJoueur().getPosition()
        );

        assertEquals(1, partie.getSallesVisitees().size());
    }

    @Test
    void joueurNePeutPasTraverserPorteVerrouillee() {
        deplacer(Direction.EST, 2);

        assertFalse(partie.deplacerJoueur(Direction.EST));

        assertEquals(
            new Position(5, 3),
            partie.getJoueur().getPosition()
        );
    }

    @Test
    void choisirCleBibliotheque() {
        choisirPremiereCle(1);

        assertNotNull(
            partie.getJoueur()
                .getInventaire()
                .rechercher("cle_bibliotheque")
        );
    }

    @Test
    void choisirCleDonjon() {
        choisirPremiereCle(2);

        assertNotNull(
            partie.getJoueur()
                .getInventaire()
                .rechercher("cle_donjon")
        );
    }

    @Test
    void deverrouillageConsommeLaCle() {
        choisirPremiereCle(1);

        deplacer(Direction.OUEST, 1);

        assertTrue(partie.interagir());

        assertNull(
            partie.getJoueur()
                .getInventaire()
                .rechercher("cle_bibliotheque")
        );

        assertFalse(
            partie.getSalleActuelle()
                .getPorteAdjacente(
                    partie.getJoueur().getPosition()
                )
                .estVerrouillee()
        );
    }

    @Test
    void refusDeverrouillageSansCle() {
        deplacer(Direction.EST, 2);

        assertTrue(partie.interagir());

        assertTrue(
            partie.getSalleActuelle()
                .getPorteAdjacente(
                    partie.getJoueur().getPosition()
                )
                .estVerrouillee()
        );

        assertTrue(
            partie.getDernierMessage().contains("nécessaire")
        );
    }

    @Test
    void progressionBibliothequePuisDonjon() {
        choisirPremiereCle(1);

        entrerBibliotheque();
        recupererCleDonjon();
        retournerDepuisBibliotheque();

        entrerDonjonDepuisEntreeOuest();

        assertEquals(3, partie.getSallesVisitees().size());
    }

    @Test
    void cleFinaleDisponibleApresVisiteDesDeuxSalles() {
        choisirPremiereCle(1);

        entrerBibliotheque();
        recupererCleDonjon();
        retournerDepuisBibliotheque();

        entrerDonjonDepuisEntreeOuest();
        retournerDepuisDonjon();

        recevoirCleTresorDepuisEntreeEst();

        assertNotNull(
            partie.getJoueur()
                .getInventaire()
                .rechercher("cle_tresor")
        );
    }

    @Test
    void victoireApresInteractionAvecTresor() {
        choisirPremiereCle(1);

        entrerBibliotheque();
        recupererCleDonjon();
        retournerDepuisBibliotheque();

        entrerDonjonDepuisEntreeOuest();
        retournerDepuisDonjon();

        recevoirCleTresorDepuisEntreeEst();

        gagnerDepuisPositionDeuxTrois();
    }

    @Test
    void quitterPartieChangeEtat() {
        partie.quitter();

        assertEquals(
            EtatPartie.ABANDONNEE,
            partie.getEtat()
        );
    }

    @Test
    void impossibleDeSeDeplacerApresAbandon() {
        partie.quitter();

        Position positionInitiale =
            partie.getJoueur().getPosition();

        assertFalse(
            partie.deplacerJoueur(Direction.NORD)
        );

        assertEquals(
            positionInitiale,
            partie.getJoueur().getPosition()
        );
    }

    @Test
    void interactionImpossibleSansPartieDemarree() {
        Partie nouvellePartie = new Partie();

        assertFalse(nouvellePartie.interagir());
        assertFalse(nouvellePartie.choisirCleInitiale(1));
    }

    @Test
    void impossibleDeChoisirCleSansDialogue() {
        assertFalse(partie.choisirCleInitiale(1));
    }

    @Test
    void ramassageImpossibleSiObjetAbsent() {
        assertFalse(
            partie.ramasserObjet("objet_inexistant")
        );

        assertTrue(
            partie.getDernierMessage()
                .contains("Aucun objet correspondant")
        );
    }

    @Test
    void quitterDialogueSansRecevoirCle() {
        deplacer(Direction.OUEST, 1);

        assertTrue(partie.interagir());
        assertTrue(partie.choisirCleInitiale(3));

        assertFalse(partie.isDialogueEnCours());

        assertTrue(
            partie.getJoueur()
                .getInventaire()
                .getObjets()
                .isEmpty()
        );
    }
}