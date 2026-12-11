package jeu.modele;

public class PNJAmical extends PNJ {
    private boolean choixInitialEffectue;
    private boolean cleFinaleRemise;

    public PNJAmical(Position position) {
        super(position);
        this.choixInitialEffectue = false;
        this.cleFinaleRemise = false;
    }

    public Cle donnerCle(String code) {
        if (code == null) {
            return null;
        }
        switch (code) {
            case "cle_bibliotheque":
                if (choixInitialEffectue) {
                    return null;
                }
                choixInitialEffectue = true;
                return new Cle(
                        "cle_bibliotheque",
                        "Clé de la bibliothèque",
                        "Ouvre la porte de la bibliothèque abandonnée.",
                        null,
                        "cle_bibliotheque"
                );
            case "cle_donjon":
                if (choixInitialEffectue) {
                    return null;
                }
                choixInitialEffectue = true;
                return new Cle(
                        "cle_donjon",
                        "Clé du donjon",
                        "Ouvre la porte du donjon.",
                        null,
                        "cle_donjon"
                );
            case "cle_tresor":
                if (cleFinaleRemise) {
                    return null;
                }
                cleFinaleRemise = true;
                return new Cle(
                        "cle_tresor",
                        "Clé du trésor",
                        "Ouvre la porte de la salle du trésor.",
                        null,
                        "cle_tresor"
                );
            default:
                return null;
        }
    }

    public boolean isChoixInitialEffectue() {
        return choixInitialEffectue;
    }

    public boolean isCleFinaleRemise() {
        return cleFinaleRemise;
    }
}
