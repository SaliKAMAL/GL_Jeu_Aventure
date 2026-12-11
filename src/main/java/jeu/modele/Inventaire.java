package jeu.modele;

import java.util.ArrayList;
import java.util.List;

public class Inventaire {
    private int capaciteMaximale = 5;
    private List<Objet> objets;

    public Inventaire() {
        this.capaciteMaximale = capaciteMaximale;
        this.objets = new ArrayList<>();
    }

    public boolean ajouter(Objet o) {
        if (estPlein() || o == null) return false;
        objets.add(o);
        return true;
    }

    public Objet enlever(String nom) {
        for(Objet o : objets){
            if (o.getId().equalsIgnoreCase(nom) || o.getNom().equalsIgnoreCase(nom)){
                objets.remove(o);
                return o;   
            };
        }
        return null;
    }

    public Objet rechercher(String nom) {
        for(Objet o : objets){
            if (o.getId().equalsIgnoreCase(nom) || o.getNom().equalsIgnoreCase(nom)){
                return o;
            };
        }
        return null;
    }

    public boolean estPlein() {
        return (objets.size() >= capaciteMaximale);
    }

    public List<Objet> getObjets() {
        return objets;
    }

    public int getCapaciteMaximale() {
        return capaciteMaximale;
    }
}
