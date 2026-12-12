package jeu.vue;

import jeu.modele.*;

public class VueTextuelle implements ObservateurModele {

    @Override
    public void mettreAJour(Partie partie) {
        if (partie == null) {
            return;
        }

        System.out.println();

        if (partie.getSalleActuelle() != null) {
            afficherSalle(partie);
        }

        String message = partie.getDernierMessage();

        if (message != null && !message.isBlank()) {
            System.out.println(message);
        }

        System.out.println();
    }

    private void afficherSalle(Partie partie) {
        Salle salle = partie.getSalleActuelle();
        Position joueur = partie.getJoueur().getPosition();

        System.out.println("=== " + salle.getNom() + " ===");

        for (int y = 0; y < salle.getHauteur(); y++) {
            StringBuilder ligne = new StringBuilder();

            for (int x = 0; x < salle.getLargeur(); x++) {
                Position position = new Position(x, y);

                char symbole = obtenirSymbole(
                    salle,
                    joueur,
                    position
                );

                ligne.append(symbole).append(' ');
            }

            System.out.println(ligne);
        }
    }

    private char obtenirSymbole(
        Salle salle,
        Position joueur,
        Position position
    ) {

        if (position.equals(joueur)) {
            return 'P';
        }

        PNJAmical amical = salle.getPnjAmical();

        if (amical != null
            && position.equals(amical.getPosition())) {
            return 'A';
        }

        PNJHostile hostile = salle.getPnjHostile();

        if (hostile != null
            && position.equals(hostile.getPosition())) {
            return 'H';
        }

        Tresor tresor = salle.getTresor();

        if (tresor != null
            && position.equals(tresor.getPosition())) {
            return 'T';
        }

        Porte porte = salle.getPorteA(position);

        if (porte != null) {
            return porte.estVerrouillee() ? 'D' : 'O';
        }

        Objet objet = salle.getObjetA(position);

        if (objet instanceof Cle) {
            return 'C';
        }

        if (objet instanceof ObjetEtourdissement) {
            return 'E';
        }

        if (salle.estMur(position)) {
            return '#';
        }

        return '.';
    }

    public void afficherAide() {
        System.out.println("""
            
            ===== COMMANDES =====

            demarrer          : commencer une partie
            aller nord        : se déplacer au nord
            aller sud         : se déplacer au sud
            aller est         : se déplacer à l'est
            aller ouest       : se déplacer à l'ouest

            observer          : observer la salle
            inventaire       : consulter l'inventaire

            ramasser <objet>  : ramasser un objet
            deposer <objet>   : déposer un objet
            utiliser <objet>  : utiliser un objet

            interagir         : interagir avec un élément adjacent

            aide              : afficher cette aide
            quitter           : quitter la partie

            Pendant le dialogue :
            1 : clé de la bibliothèque
            2 : clé du donjon
            3 : quitter le dialogue

            ===== LÉGENDE =====

            P : joueur
            A : personnage amical
            H : personnage hostile
            D : porte verrouillée
            O : porte déverrouillée
            C : clé
            E : objet d'étourdissement
            T : trésor
            # : mur
            . : case accessible
            """);
    }

    public void afficherInventaire(Inventaire inventaire) {
        if (inventaire == null) {
            System.out.println("Inventaire indisponible.");
            return;
        }

        System.out.println("=== INVENTAIRE ===");

        int numero = 1;

        for (Objet objet : inventaire.getObjets()) {
            System.out.printf(
                "%d. %s (%s)%n",
                numero++,
                objet.getNom(),
                objet.getId()
            );
        }

        while (numero <= inventaire.getCapaciteMaximale()) {
            System.out.printf("%d. [Vide]%n", numero++);
        }
    }

    public void afficherObservation(Partie partie) {
        if (partie == null || partie.getSalleActuelle() == null) {
            System.out.println("Aucune salle à observer.");
            return;
        }

        Salle salle = partie.getSalleActuelle();

        System.out.println("=== OBSERVATION ===");
        System.out.println(salle.getDescription());

        System.out.println("Objets présents :");

        if (salle.getObjets().isEmpty()) {
            System.out.println("- Aucun objet.");
        } else {
            for (Objet objet : salle.getObjets()) {
                System.out.println(
                    "- " + objet.getNom()
                    + " (" + objet.getId() + ")"
                    + " : " + objet.getDescription()
                );
            }
        }

        if (salle.getPnjAmical() != null) {
            System.out.println("- Un personnage amical est présent.");
        }

        if (salle.getPnjHostile() != null) {
            System.out.println("- Un personnage hostile est présent.");
        }

        if (salle.getTresor() != null) {
            System.out.println("- Un trésor est visible.");
        }

        System.out.println("Portes :");

        for (Porte porte : salle.getPortes()) {
            System.out.println(
                "- " + (
                    porte.estVerrouillee()
                        ? "Verrouillée"
                        : "Déverrouillée"
                )
                + " (" + porte.getCodeCle() + ")"
            );
        }
    }

    public void afficherMessage(String message) {
        System.out.println(message);
    }
}
