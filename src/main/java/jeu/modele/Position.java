package jeu.modele;
import java.util.Objects;


public class Position {
    private int x;
    private int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Position deplacer(Direction d) {
        switch(d){
            case NORD:
                return new Position(x, y - 1);
            case SUD:
                return new Position(x, y + 1);
            case EST:
                return new Position(x + 1, y);
            case OUEST:
                return new Position(x - 1, y);
            default:
                return this;
        }
    }

    public boolean estAdjacente(Position autre) {
        int manhattan_distance = Math.abs(this.getX() - autre.getX()) + Math.abs(this.getY() - autre.getY());
        return (manhattan_distance == 1);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position autre)) return false;
        return this.x == autre.x && this.y == autre.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
