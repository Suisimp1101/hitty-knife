package src.model;

import java.util.ArrayList;

import src.model.Entite.Cible;
import src.model.Entite.Couteau;
import src.view.ChargeImage;

public class GameState {
    private int score;
    private static ArrayList<Couteau> couteauxActifs;
    private static ArrayList<Cible> ciblesActives;

    public ArrayList<Couteau> getCouteauActif() {
        return couteauxActifs;
    }

    /**
     * Adds knives in hand
     * @param c : an array of Knives to add in-game
     */
    public void addKnives(Couteau... c) {
        for(int i = 0; i < c.length; i++) {
            couteauxActifs.add(c[i]);
        }
    }

    /**
     * Removes a knife from the list
     * @param c : the removed knife
     */
    public static void removeKnife(Couteau c) {
        couteauxActifs.remove(c);
    }

    public ArrayList<Cible> getCiblesActives() {
        return ciblesActives;
    }

    /**
     * Adds targets in game
     * @param c : an array of Targets to add in-game
     */
    public void addTargets(Cible... c) {
        for(int i = 0; i < c.length; i++) {
            ciblesActives.add(c[i]);
        }
    }

    /**
     * Removes a target from the list
     * @param c : the destroyed target
     */
    public static void removeTarget(Cible c) {
        ciblesActives.remove(c);
    }

    /**
     * 
     * @return the actual score
     */
    public int getScore() {
        return score;
    }

    public GameState () {
        score = 0;
        couteauxActifs = new ArrayList<Couteau>();
        ciblesActives = new ArrayList<Cible>();

        //tests
        couteauxActifs.add(new Couteau(new Vecteur(new Coord(100, 800), new Coord(100,100)), ChargeImage.couteau, 1, 1));
        couteauxActifs.add(new Couteau(new Vecteur(new Coord(500, 800), new Coord(100,100)), ChargeImage.couteau, 1, 1));
        couteauxActifs.add(new Couteau(new Vecteur(new Coord(100, 100), new Coord(200,200)), ChargeImage.couteau, 1, 1));
        couteauxActifs.add(new Couteau(new Vecteur(new Coord(800, 800), new Coord(-500,100)), ChargeImage.couteau, 1, 1));
        ciblesActives.add(new Cible(new Vecteur(new Coord(100,400), new Coord(400, 400)), ChargeImage.cible, 1, 0));
        ciblesActives.add(new Cible(new Vecteur(new Coord(100,700), new Coord(400, 700)), ChargeImage.cible, 1, 0));

    }

    /**
     * Fonction update(), qui met à jour le model du jeu, elle sera appelée dans le timer de rafraichissement
     * 
     * doit : 
     *  -mettre en place les déplacements (appeler les fonctions de déplacements sur tout les objets)
     *  -
     */ 
    public void update() {
        for(Couteau c : couteauxActifs) {
            //déplace les couteaux (mise à jour des coord)
            if(c.isRotating()){
                //c.addRotation();
            }else{
                c.launchKnife();
            }
            c.stopRotation();
            c.deplacementEnVecteur();
        }

        for(Cible c : ciblesActives) {
            //déplace les cibles
            c.deplacementEnVecteur();
        }
    }
}
