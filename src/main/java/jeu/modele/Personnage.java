package jeu.modele;

public abstract class Personnage {
    protected Position position;

    public Personnage(Position position) {
        this.position = position;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position pos) {
        this.position = pos;
    }
}
