package jeu.modele;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Inventaire {

    private static final int CAPACITE_MAXIMALE = 5;

    private final List<Objet> objets;

    public Inventaire() {
        this.objets = new ArrayList<>();
    }

    /**
     * Ajoute un objet si l'inventaire possède une place disponible.
     *
     * @return true si l'objet a été ajouté, false sinon.
     */
    public boolean ajouter(Objet objet) {
        if (objet == null || estPlein() || objets.contains(objet)) {
            return false;
        }

        objets.add(objet);
        return true;
    }

    /**
     * Retire un objet recherché par son identifiant ou son nom.
     *
     * @return l'objet retiré, ou null s'il est introuvable.
     */
    public Objet enlever(String nom) {
        if (nom == null || nom.isBlank()) {
            return null;
        }

        Iterator<Objet> iterator = objets.iterator();

        while (iterator.hasNext()) {
            Objet objet = iterator.next();

            if (correspond(objet, nom)) {
                iterator.remove();
                return objet;
            }
        }

        return null;
    }

    /**
     * Recherche un objet sans le retirer de l'inventaire.
     */
    public Objet rechercher(String nom) {
        if (nom == null || nom.isBlank()) {
            return null;
        }

        for (Objet objet : objets) {
            if (correspond(objet, nom)) {
                return objet;
            }
        }

        return null;
    }

    /**
     * Vérifie si l'inventaire a atteint sa capacité maximale.
     */
    public boolean estPlein() {
        return objets.size() >= CAPACITE_MAXIMALE;
    }

    /**
     * Retourne une liste non modifiable des objets transportés.
     */
    public List<Objet> getObjets() {
        return List.copyOf(objets);
    }

    public int getCapaciteMaximale() {
        return CAPACITE_MAXIMALE;
    }

    /**
     * Compare un identifiant ou un nom sans tenir compte de la casse.
     */
    private boolean correspond(Objet objet, String nom) {
        return objet.getId().equalsIgnoreCase(nom)
            || objet.getNom().equalsIgnoreCase(nom);
    }
}