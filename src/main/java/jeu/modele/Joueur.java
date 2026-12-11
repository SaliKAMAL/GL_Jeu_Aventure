package jeu.modele;

public class Joueur extends Personnage {
    private Inventaire inventaire;

    public Joueur(Position position) {
        super(position);
        this.inventaire = new Inventaire();
    }

    public boolean ramasser(Objet o) {
        if (inventaire.ajouter(o)){
            o.setPosition(null);
            return true;
        }
        return false;
    }

    public Objet deposer(String nom) {
        return inventaire.enlever(nom);
    }

    public Inventaire getInventaire() {
        return inventaire;
    }
}
