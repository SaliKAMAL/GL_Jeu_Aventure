package jeu.modele;

import java.util.List;
import java.util.Set;

public class Partie {
    private EtatPartie etat;
    private String dernierMessage;
    private Monde monde;
    private Joueur joueur;
    private Salle salleActuelle;
    private Set<Salle> sallesVisitees;
    private List<ObservateurModele> observateurs;

    public Partie() {

    }

    public void demarrer() {

    }

    public boolean deplacerJoueur(Direction d) {

    }

    public boolean interagir() {

    }

    public boolean choisirCleInitiale(int choix) {

    }

    public boolean ramasserObjet(String nom) {

    }

    public boolean deposerObjet(String nom) {

    }

    public boolean utiliserObjet(String nom) {

    }

    public void quitter() {

    }

    public void ajouterObservateur(ObservateurModele o) {

    }

    public void notifierObservateurs() {

    }

    public EtatPartie getEtat() {

    }

    public String getDernierMessage() {

    }

    public Salle getSalleActuelle() {

    }

    public Joueur getJoueur() {

    }

    public Set<Salle> getSallesVisitees() {

    }
}
