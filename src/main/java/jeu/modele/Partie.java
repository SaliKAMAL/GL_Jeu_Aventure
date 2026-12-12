package jeu.modele;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Partie {
    private EtatPartie etat;
    private String dernierMessage;
    private Monde monde;
    private Joueur joueur;
    private Salle salleActuelle;
    private Set<Salle> sallesVisitees;
    private List<ObservateurModele> observateurs;
    private boolean dialogueEnCours;

    public Partie() {
        this.etat = EtatPartie.NON_DEMARREE;
        this.dernierMessage = "";
        this.sallesVisitees = new HashSet<>();
        this.observateurs = new ArrayList<>();
        this.dialogueEnCours = false;
    }

    public void demarrer() {
        this.monde = new Monde("Jeu d'aventure");
        this.salleActuelle = monde.getSalleDepart();
        this.joueur = new Joueur(new Position(3, 3));
        this.sallesVisitees.clear();
        this.sallesVisitees.add(salleActuelle);
        this.dialogueEnCours = false;
        this.etat = EtatPartie.EN_COURS;
        this.dernierMessage = "La partie commence ! Parlez au personnage amical (interagir).";
        notifierObservateurs();
    }

    public boolean deplacerJoueur(Direction d) {
        if (etat != EtatPartie.EN_COURS || d == null) {
            return false;
        }

        Position cible = joueur.getPosition().deplacer(d);

        Porte porte = salleActuelle.getPorteA(cible);
        if (porte != null) {
            if (porte.estVerrouillee()) {
                dernierMessage = "Cette porte est verrouillée. Utilisez 'interagir' avec la bonne clé.";
                notifierObservateurs();
                return false;
            }
            Salle ancienneSalle = salleActuelle;
            salleActuelle = porte.getDestination(ancienneSalle);
            joueur.setPosition(porte.getSpawnDepuis(ancienneSalle));
            sallesVisitees.add(salleActuelle);

            // Replacer le PNJ hostile a sa position initiale pour eviter une defaite instantanee
            if (salleActuelle.getPnjHostile() != null) {
                salleActuelle.getPnjHostile().reinitialiserPosition();
            }

            dernierMessage = "Vous entrez dans : " + salleActuelle.getNom() + ".";
            notifierObservateurs();
            return true;
        }

        if (!salleActuelle.estAccessible(cible)) {
            dernierMessage = "Déplacement impossible : un mur ou un obstacle bloque le passage.";
            notifierObservateurs();
            return false;
        }

        joueur.setPosition(cible);
        dernierMessage = "Vous vous déplacez vers " + d + ".";

        PNJHostile ennemi = salleActuelle.getPnjHostile();
        if (ennemi != null) {
            if (ennemi.toucheJoueur(joueur.getPosition())) {
                etat = EtatPartie.PERDUE;
                dernierMessage = "Le personnage hostile vous a attrapé. Partie perdue.";
                notifierObservateurs();
                return true;
            }

            ennemi.deplacer(joueur.getPosition(), salleActuelle);

            if (ennemi.toucheJoueur(joueur.getPosition())) {
                etat = EtatPartie.PERDUE;
                dernierMessage = "Le personnage hostile vous a attrapé. Partie perdue.";
            }
        }

        notifierObservateurs();
        return true;
    }

    public boolean interagir() {
        if (etat != EtatPartie.EN_COURS) {
            return false;
        }

        Position posJoueur = joueur.getPosition();

        //Interaction avec le tresor -> victoire
        Tresor tresor = salleActuelle.getTresor();
        if (tresor != null && posJoueur.estAdjacente(tresor.getPosition())) {
            tresor.recuperer();
            etat = EtatPartie.GAGNEE;
            dernierMessage = "Félicitations ! Vous avez récupéré le trésor. Partie gagnée !";
            notifierObservateurs();
            return true;
        }

        //Interaction avec le personnage amical
        PNJAmical pnj = salleActuelle.getPnjAmical();
        if (pnj != null && posJoueur.estAdjacente(pnj.getPosition())) {
            if (!pnj.isChoixInitialEffectue()) {
                dialogueEnCours = true;
                dernierMessage = "Personnage amical : Choisissez votre première clé :\n"
                        + "  1 - Prendre la clé de la bibliothèque\n"
                        + "  2 - Prendre la clé du donjon\n"
                        + "  3 - Quitter le dialogue";
            } else if (!pnj.isCleFinaleRemise() && sallesVisitees.size() >= 3) {
                if (joueur.getInventaire().estPlein()) {
                    dernierMessage = "L'inventaire est plein. Libérez une place puis revenez me parler.";
                } else {
                    Cle cleFinale = pnj.donnerCle("cle_tresor");
                    joueur.ramasser(cleFinale);
                    dernierMessage = "Personnage amical : Bravo ! Vous recevez la clé du trésor (cle_tresor).";
                }
            } else if (pnj.isCleFinaleRemise()) {
                dernierMessage = "Personnage amical : Ouvrez la porte nord pour récupérer le trésor !";
            } else {
                dernierMessage = "Personnage amical : Explorez la bibliothèque et le donjon, puis revenez me voir.";
            }
            notifierObservateurs();
            return true;
        }

        //check porte
        Porte porte = salleActuelle.getPorteAdjacente(posJoueur);
        if (porte != null) {
            if (!porte.estVerrouillee()) {
                dernierMessage = "Cette porte est déjà déverrouillée. Avancez vers elle pour changer de salle.";
                notifierObservateurs();
                return true;
            }

            Objet cle = joueur.getInventaire().rechercher(porte.getCodeCle());
            if (cle != null) {
                porte.deverrouiller();
                joueur.deposer(cle.getId());
                dernierMessage = "Porte déverrouillée. Clé retirée de l'inventaire.";
            } else {
                dernierMessage = "La clé (" + porte.getCodeCle() + ") est nécessaire.";
            }
            notifierObservateurs();
            return true;
        }

        dernierMessage = "Aucune interaction disponible à proximité.";
        notifierObservateurs();
        return false;
    }

    public boolean choisirCleInitiale(int choix) {

        if (etat != EtatPartie.EN_COURS || !dialogueEnCours) {
            return false;
        }

        if (salleActuelle == null || joueur == null) {
            dialogueEnCours = false;
            dernierMessage = "Dialogue impossible : partie non initialisée.";
            notifierObservateurs();
            return false;
        }

        PNJAmical pnj = salleActuelle.getPnjAmical();

        if (pnj == null
                || !joueur.getPosition().estAdjacente(pnj.getPosition())) {

            dialogueEnCours = false;
            dernierMessage =
                "Dialogue interrompu : vous devez être à proximité du personnage amical.";

            notifierObservateurs();
            return false;
        }

        if (choix == 3) {
            dialogueEnCours = false;
            dernierMessage = "Vous quittez le dialogue.";
            notifierObservateurs();
            return true;
        }

        if (pnj.isChoixInitialEffectue()) {
            dialogueEnCours = false;
            dernierMessage = "Une première clé a déjà été choisie.";
            notifierObservateurs();
            return false;
        }

        String codeCle;

        switch (choix) {
            case 1:
                codeCle = "cle_bibliotheque";
                break;

            case 2:
                codeCle = "cle_donjon";
                break;

            default:
                dernierMessage = "Choix invalide. Saisissez 1, 2 ou 3.";
                notifierObservateurs();
                return false;
        }

        if (joueur.getInventaire().estPlein()) {
            dialogueEnCours = false;
            dernierMessage =
                "L'inventaire est plein. Libérez une place puis revenez me parler.";

            notifierObservateurs();
            return false;
        }

        Cle cle = pnj.donnerCle(codeCle);

        if (cle == null) {
            dialogueEnCours = false;
            dernierMessage = "Le personnage amical ne peut pas remettre cette clé.";
            notifierObservateurs();
            return false;
        }

        boolean ajoutee = joueur.ramasser(cle);

        if (!ajoutee) {
            dialogueEnCours = false;
            dernierMessage = "Impossible d'ajouter la clé à l'inventaire.";
            notifierObservateurs();
            return false;
        }

        dialogueEnCours = false;

        dernierMessage =
            "Vous recevez : " + cle.getNom() + " (" + cle.getId() + ").";

        notifierObservateurs();
        return true;
    }

    public boolean ramasserObjet(String nom) {
        if (etat != EtatPartie.EN_COURS || nom == null) {
            return false;
        }

        Objet cible = null;
        for (Objet o : salleActuelle.getObjets()) {
            if (joueur.getPosition().equals(o.getPosition())) {
                if (o.getId().equalsIgnoreCase(nom) || o.getNom().equalsIgnoreCase(nom)) {
                    cible = o;
                    break;
                }
            }
        }

        if (cible == null) {
            dernierMessage = "Aucun objet correspondant sur votre case.";
            notifierObservateurs();
            return false;
        }

        if (joueur.getInventaire().estPlein()) {
            dernierMessage = "L'inventaire est plein.";
            notifierObservateurs();
            return false;
        }

        salleActuelle.retirerObjet(cible.getId());
        joueur.ramasser(cible);
        dernierMessage = "Objet ramassé : " + cible.getNom() + " (" + cible.getId() + ").";
        notifierObservateurs();
        return true;
    }

    public boolean deposerObjet(String nom) {
        if (etat != EtatPartie.EN_COURS || nom == null) {
            return false;
        }

        Objet objet = joueur.deposer(nom);
        if (objet == null) {
            dernierMessage = "Objet introuvable dans votre inventaire.";
            notifierObservateurs();
            return false;
        }

        objet.setPosition(joueur.getPosition());
        salleActuelle.ajouterObjet(objet);
        dernierMessage = "Objet déposé : " + objet.getNom() + ".";
        notifierObservateurs();
        return true;
    }

    public boolean utiliserObjet(String nom) {
        if (etat != EtatPartie.EN_COURS || nom == null) {
            return false;
        }

        Objet objet = joueur.getInventaire().rechercher(nom);
        if (objet == null) {
            dernierMessage = "Cet objet n'est pas dans votre inventaire.";
            notifierObservateurs();
            return false;
        }

        if (objet instanceof ObjetEtourdissement) {
            PNJHostile ennemi = salleActuelle.getPnjHostile();
            if (ennemi == null) {
                dernierMessage = "Impossible d'utiliser cet objet : aucun personnage hostile dans cette salle.";
                notifierObservateurs();
                return false;
            }
            ObjetEtourdissement etour = (ObjetEtourdissement) objet;
            ennemi.activerEtourdissement(etour.getDureeEffet());
            joueur.deposer(objet.getId());
            dernierMessage = "Le personnage hostile est étourdi pour " + etour.getDureeEffet() + " déplacements !";
            notifierObservateurs();
            return true;
        }

        if (objet instanceof Cle) {
            Cle cle = (Cle) objet;
            Porte porte = salleActuelle.getPorteAdjacente(joueur.getPosition());
            if (porte != null && porte.estVerrouillee() && porte.getCodeCle().equals(cle.getCode())) {
                porte.deverrouiller();
                joueur.deposer(cle.getId());
                dernierMessage = "Porte déverrouillée. Clé retirée de l'inventaire.";
                notifierObservateurs();
                return true;
            }
            dernierMessage = "Impossible d'utiliser cette clé ici.";
            notifierObservateurs();
            return false;
        }

        dernierMessage = "Impossible d'utiliser cet objet.";
        notifierObservateurs();
        return false;
    }

    public void quitter() {
        this.etat = EtatPartie.ABANDONNEE;
        this.dialogueEnCours = false;
        this.dernierMessage = "Vous avez abandonné la partie.";
        notifierObservateurs();
    }

    public void ajouterObservateur(ObservateurModele o) {
        if (o != null) {
            observateurs.add(o);
        }
    }

    public void notifierObservateurs() {
        for (ObservateurModele o : observateurs) {
            o.mettreAJour(this);
        }
    }

    public EtatPartie getEtat() {
        return etat;
    }

    public String getDernierMessage() {
        return dernierMessage;
    }

    public Salle getSalleActuelle() {
        return salleActuelle;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public Set<Salle> getSallesVisitees() {
        return sallesVisitees;
    }

    public boolean isDialogueEnCours() {
        return dialogueEnCours;
    }
}
