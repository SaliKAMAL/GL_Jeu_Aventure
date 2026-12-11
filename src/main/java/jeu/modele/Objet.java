package jeu.modele;

public abstract class Objet {
    protected String id;
    protected String nom;
    protected String description;
    protected Position position;

    public Objet(String id, String nom, String description, Position position) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.position = position;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}
