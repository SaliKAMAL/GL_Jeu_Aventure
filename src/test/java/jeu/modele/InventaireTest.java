package jeu.modele;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventaireTest {

    private Inventaire inventaire;

    @BeforeEach
    void initialiser() {
        inventaire = new Inventaire();
    }

    private Cle creerCle(String id) {
        return new Cle(
            id,
            "Clé " + id,
            "Clé de test",
            null,
            id
        );
    }

    @Test
    void ajouterObjetDisponible() {
        Cle cle = creerCle("cle_1");

        assertTrue(inventaire.ajouter(cle));
        assertEquals(1, inventaire.getObjets().size());
        assertSame(cle, inventaire.rechercher("cle_1"));
    }

    @Test
    void refuserSixiemeObjet() {
        for (int i = 1; i <= 5; i++) {
            assertTrue(inventaire.ajouter(
                creerCle("cle_" + i)
            ));
        }

        assertTrue(inventaire.estPlein());
        assertFalse(inventaire.ajouter(creerCle("cle_6")));
        assertEquals(5, inventaire.getObjets().size());
    }

    @Test
    void rechercherObjetParNomOuIdentifiant() {
        Cle cle = creerCle("cle_bibliotheque");

        inventaire.ajouter(cle);

        assertSame(
            cle,
            inventaire.rechercher("cle_bibliotheque")
        );

        assertSame(
            cle,
            inventaire.rechercher("CLÉ CLE_BIBLIOTHEQUE")
        );
    }

    @Test
    void enleverObjetExistant() {
        Cle cle = creerCle("cle_donjon");

        inventaire.ajouter(cle);

        Objet retire = inventaire.enlever("cle_donjon");

        assertSame(cle, retire);
        assertTrue(inventaire.getObjets().isEmpty());
        assertNull(inventaire.rechercher("cle_donjon"));
    }

    @Test
    void refuserObjetNull() {
        assertFalse(inventaire.ajouter(null));
        assertTrue(inventaire.getObjets().isEmpty());
    }

    @Test
    void empecherModificationExterne() {
        inventaire.ajouter(creerCle("cle_1"));

        assertThrows(
            UnsupportedOperationException.class,
            () -> inventaire.getObjets().clear()
        );

        assertEquals(1, inventaire.getObjets().size());
    }
}