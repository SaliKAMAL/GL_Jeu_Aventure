package jeu.modele;

public class ObjetEtourdissement extends Objet {
    private int dureeEffet = 2;

    public ObjetEtourdissement(String id, String nom, String description, Position position) {
        super(id, nom, description, position);
    }

    public int getDureeEffet() {
        return dureeEffet;
    }
}
