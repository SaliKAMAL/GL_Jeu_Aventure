package jeu.modele;

public class Tresor {
    private Position position;
    private boolean recupere;

    public Tresor(Position position) {
        this.position = position;
        this.recupere = false;
    }

    public Position getPosition() {
        return position;
    }

    public void recuperer() {
        this.recupere = true;
    }

    public boolean estRecupere() {
        return recupere;
    }
}
