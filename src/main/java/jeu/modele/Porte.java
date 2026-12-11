package jeu.modele;

public class Porte {
    private Position positionA;
    private Position positionB;
    private Salle salleA;
    private Salle salleB;
    private Position spawnA;
    private Position spawnB;
    private String codeCle;
    private EtatPorte etat;

    public Porte(Salle salleA, Position positionA, Position spawnA,
                 Salle salleB, Position positionB, Position spawnB,
                 String codeCle) {

        this.salleA = salleA;
        this.salleB = salleB;
        this.positionA = positionA;
        this.positionB = positionB;
        this.spawnA = spawnA;
        this.spawnB = spawnB;
        this.codeCle = codeCle;
        this.etat = EtatPorte.VERROUILLEE;
    }

    public boolean estVerrouillee() {
        return (etat == EtatPorte.VERROUILLEE);
    }

    public void deverrouiller() {
        this.etat = EtatPorte.DEVERROUILLEE;
    }

    public EtatPorte getEtat() {
        return etat;
    }

    public String getCodeCle() {
        return codeCle;
    }

    public Salle getDestination(Salle s) {
        if (s == salleA) {
            return salleB;
        }
        if (s == salleB) {
            return salleA;
        }
        return null;
    }

    public Position getPositionDans(Salle s) {
        if (s == salleA){
            return positionA;
        }
        if (s == salleB){
            return positionB;
        }
        return null;
    }

    public Position getSpawnDepuis(Salle s) {
        if (s == salleA){
            return spawnB;
        }
        if (s == salleB){
            return spawnA;
        }
        return null;
    }
}
