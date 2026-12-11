package jeu.modele;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Salle {
    private String nom;
    private String description;
    private int largeur;
    private int hauteur;
    private Set<Position> murs;
    private List<Objet> objets;
    private List<Porte> portes;
    private PNJAmical pnjAmical;
    private PNJHostile pnjHostile;
    private Tresor tresor;

    public Salle(String nom, String description, int largeur, int hauteur) {
        this.nom = nom;
        this.description = description;
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.murs = new HashSet<>();
        this.objets = new ArrayList<>();
        this.portes = new ArrayList<>();
    }

    public boolean estAccessible(Position p) {
        if (p == null) {
            return false;
        }
        if (p.getX() < 0 || p.getX() >= largeur || p.getY() < 0 || p.getY() >= hauteur) {
            return false;
        }
        if (murs.contains(p)) {
            return false;
        }
        if (pnjAmical != null && p.equals(pnjAmical.getPosition())) {
            return false;
        }
        if (tresor != null && p.equals(tresor.getPosition())) {
            return false;
        }
        Porte porte = getPorteA(p);
        if (porte != null && porte.estVerrouillee()) {
            return false;
        }
        return true;
    }

    public Objet getObjetA(Position p) {
        if (p == null) {
            return null;
        }
        for (Objet o : objets) {
            if (p.equals(o.getPosition())) {
                return o;
            }
        }
        return null;
    }

    public void ajouterObjet(Objet o) {
        if (o != null) {
            objets.add(o);
        }
    }

    public Objet retirerObjet(String nom) {
        if (nom == null) {
            return null;
        }
        for (Objet o : objets) {
            if (o.getId().equalsIgnoreCase(nom) || o.getNom().equalsIgnoreCase(nom)) {
                objets.remove(o);
                return o;
            }
        }
        return null;
    }

    public Porte getPorteAdjacente(Position p) {
        if (p == null) {
            return null;
        }
        for (Porte porte : portes) {
            Position posPorte = porte.getPositionDans(this);
            if (posPorte != null && p.estAdjacente(posPorte)) {
                return porte;
            }
        }
        return null;
    }

    public Porte getPorteA(Position p) {
        if (p == null) {
            return null;
        }
        for (Porte porte : portes) {
            Position posPorte = porte.getPositionDans(this);
            if (posPorte != null && p.equals(posPorte)) {
                return porte;
            }
        }
        return null;
    }

    public void ajouterMur(Position p) {
        if (p != null) {
            murs.add(p);
        }
    }

    public boolean estMur(Position p) {
        return murs.contains(p);
    }

    public void ajouterPorte(Porte porte) {
        if (porte != null) {
            portes.add(porte);
        }
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public int getLargeur() {
        return largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public List<Objet> getObjets() {
        return objets;
    }

    public List<Porte> getPortes() {
        return portes;
    }

    public PNJAmical getPnjAmical() {
        return pnjAmical;
    }

    public void setPnjAmical(PNJAmical pnjAmical) {
        this.pnjAmical = pnjAmical;
    }

    public PNJHostile getPnjHostile() {
        return pnjHostile;
    }

    public void setPnjHostile(PNJHostile pnjHostile) {
        this.pnjHostile = pnjHostile;
    }

    public Tresor getTresor() {
        return tresor;
    }

    public void setTresor(Tresor tresor) {
        this.tresor = tresor;
    }
}
