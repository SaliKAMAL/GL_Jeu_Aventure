package jeu.modele;

public class PNJHostile extends PNJ {
    private int toursEtourdissementRestants;
    private Position positionInitiale;

    public PNJHostile(Position positionInitiale) {
        super(positionInitiale);
        this.toursEtourdissementRestants = 0;
        this.positionInitiale = positionInitiale;
    }

    public void activerEtourdissement(int tours) {
        this.toursEtourdissementRestants = tours;
    }

    public boolean estEtourdi() {
        return toursEtourdissementRestants > 0;
    }

    public void deplacer(Position cible, Salle s) {
        if (cible == null || s == null) {
            return;
        }
        if (estEtourdi()) {
            toursEtourdissementRestants--;
            return;
        }

        int dx = cible.getX() - position.getX();
        int dy = cible.getY() - position.getY();

        Direction dirX = null;
        if (dx > 0) {
            dirX = Direction.EST;
        } else if (dx < 0) {
            dirX = Direction.OUEST;
        }

        Direction dirY = null;
        if (dy > 0) {
            dirY = Direction.SUD;
        } else if (dy < 0) {
            dirY = Direction.NORD;
        }

        Direction prioritaire;
        Direction secondaire;
        if (Math.abs(dx) >= Math.abs(dy)) {
            prioritaire = dirX;
            secondaire = dirY;
        } else {
            prioritaire = dirY;
            secondaire = dirX;
        }

        if (prioritaire != null) {
            Position suivante = position.deplacer(prioritaire);
            if (s.estAccessible(suivante) && s.getPorteA(suivante) == null) {
                this.position = suivante;
                return;
            }
        }

        if (secondaire != null) {
            Position suivante = position.deplacer(secondaire);
            if (s.estAccessible(suivante) && s.getPorteA(suivante) == null) {
                this.position = suivante;
            }
        }
    }

    public boolean toucheJoueur(Position pos) {
        return position.equals(pos);
    }

    public void reinitialiserPosition() {
        this.position = positionInitiale;
    }
}
