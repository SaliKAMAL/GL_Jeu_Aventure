package jeu.modele;

import java.util.ArrayList;
import java.util.List;

public class Monde {
    private String nom;
    private List<Salle> salles;

    public Monde(String nom) {
        this.nom = nom;
        this.salles = new ArrayList<>();

        Salle entree = new Salle(
                "Salle d'entrée",
                "Une salle centrale donnant accès à la bibliothèque (ouest), au donjon (est) et à la salle du trésor (nord).",
                7, 7
        );
        Salle bibliotheque = new Salle(
                "Bibliothèque abandonnée",
                "D'anciens rayonnages encombrés forment un petit labyrinthe poussiéreux.",
                7, 7
        );
        Salle donjon = new Salle(
                "Donjon",
                "Une salle sombre gardée par un personnage hostile qui rôde entre les piliers.",
                9, 7
        );
        Salle tresor = new Salle(
                "Salle du trésor",
                "Une pièce lumineuse au centre de laquelle repose le trésor tant recherché.",
                7, 5
        );

        Porte porteBibliotheque = new Porte(
                entree, new Position(0, 3), new Position(1, 3),
                bibliotheque, new Position(6, 3), new Position(5, 3),
                "cle_bibliotheque"
        );
        entree.ajouterPorte(porteBibliotheque);
        bibliotheque.ajouterPorte(porteBibliotheque);

        Porte porteDonjon = new Porte(
                entree, new Position(6, 3), new Position(5, 3),
                donjon, new Position(0, 3), new Position(1, 3),
                "cle_donjon"
        );
        entree.ajouterPorte(porteDonjon);
        donjon.ajouterPorte(porteDonjon);

        Porte porteTresor = new Porte(
                entree, new Position(3, 0), new Position(3, 1),
                tresor, new Position(3, 4), new Position(3, 3),
                "cle_tresor"
        );
        entree.ajouterPorte(porteTresor);
        tresor.ajouterPorte(porteTresor);

        salles.add(entree);
        salles.add(bibliotheque);
        salles.add(donjon);
        salles.add(tresor);

        for (Salle salle : salles) {
            for (int x = 0; x < salle.getLargeur(); x++) {
                Position haut = new Position(x, 0);
                if (salle.getPorteA(haut) == null) {
                    salle.ajouterMur(haut);
                }
                Position bas = new Position(x, salle.getHauteur() - 1);
                if (salle.getPorteA(bas) == null) {
                    salle.ajouterMur(bas);
                }
            }
            for (int y = 0; y < salle.getHauteur(); y++) {
                Position gauche = new Position(0, y);
                if (salle.getPorteA(gauche) == null) {
                    salle.ajouterMur(gauche);
                }
                Position droite = new Position(salle.getLargeur() - 1, y);
                if (salle.getPorteA(droite) == null) {
                    salle.ajouterMur(droite);
                }
            }
        }

        // Bibliotheque (rayonnages)
        bibliotheque.ajouterMur(new Position(3, 1));
        bibliotheque.ajouterMur(new Position(1, 2));
        bibliotheque.ajouterMur(new Position(3, 2));
        bibliotheque.ajouterMur(new Position(5, 2));
        bibliotheque.ajouterMur(new Position(2, 4));
        bibliotheque.ajouterMur(new Position(3, 4));

        // Donjon (piliers)
        donjon.ajouterMur(new Position(2, 2));
        donjon.ajouterMur(new Position(3, 2));
        donjon.ajouterMur(new Position(5, 2));
        donjon.ajouterMur(new Position(2, 4));
        donjon.ajouterMur(new Position(4, 4));
        donjon.ajouterMur(new Position(5, 4));

        // Salle du tresor (piliers decoratifs)
        tresor.ajouterMur(new Position(1, 1));
        tresor.ajouterMur(new Position(5, 1));

        entree.setPnjAmical(new PNJAmical(new Position(2, 2)));
        donjon.setPnjHostile(new PNJHostile(new Position(7, 3)));
        tresor.setTresor(new Tresor(new Position(3, 1)));

        bibliotheque.ajouterObjet(new Cle(
                "cle_donjon",
                "Clé du donjon",
                "Ouvre la porte du donjon.",
                new Position(1, 1),
                "cle_donjon"
        ));
        donjon.ajouterObjet(new ObjetEtourdissement(
                "etourdisseur",
                "Objet d'étourdissement",
                "Étourdit le personnage hostile pendant 2 déplacements.",
                new Position(2, 5)
        ));
        donjon.ajouterObjet(new Cle(
                "cle_bibliotheque",
                "Clé de la bibliothèque",
                "Ouvre la porte de la bibliothèque abandonnée.",
                new Position(7, 1),
                "cle_bibliotheque"
        ));
    }

    public Salle getSalleDepart() {
        return salles.get(0);
    }

    public String getNom() {
        return nom;
    }

    public List<Salle> getSalles() {
        return salles;
    }
}
