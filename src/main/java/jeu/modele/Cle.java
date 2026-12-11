package jeu.modele;

public class Cle extends Objet {
    private String code;

    public Cle(String id, String nom, String description, Position position, String code) {
        super(id, nom, description, position);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
