package src.model;

import java.util.ArrayList;
import java.awt.Point;

import src.model.Entite.Cible;
import src.model.Entite.Couteau;
import src.model.Entite.Objet;
import src.model.Vecteur;
import src.view.ChargeImage;

public class GameState {
    private int score;
    private int combo;
    private int argent;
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

    /**
     * 
     * sets score to @param n
     */
    public void setScore(int n){
        score = n;
    }

    /**
     * 
     * @return the actual combo
     */
    public int getCombo() {
        return combo;
    }

    /**
     * 
     * sets combo to @param n
     */
    public void setCombo(int n){
        combo = n;
    }

    /**
     * 
     * @return the actual argent
     */
    public int getArgent() {
        return argent;
    }

    /**
     * 
     * sets argent to @param n
     */
    public void setArgent(int n){
        argent = n;
    }

    public GameState () {
        score = 0;
        combo = 0;
        argent = 0;
        couteauxActifs = new ArrayList<Couteau>();
        ciblesActives = new ArrayList<Cible>();

        //tests
        couteauxActifs.add(new Couteau(new Vecteur(new Coord(400, 100), new Coord(850,100)), ChargeImage.couteau, 1, 1));
        couteauxActifs.add(new Couteau(new Vecteur(new Coord(300, 100), new Coord(850,100)), ChargeImage.couteau, 1, 1));
        couteauxActifs.add(new Couteau(new Vecteur(new Coord(200, 100), new Coord(850,100)), ChargeImage.couteau, 1, 1));
        couteauxActifs.add(new Couteau(new Vecteur(new Coord(100, 100), new Coord(850,100)), ChargeImage.couteau, 1, 1));
        ciblesActives.add(new Cible(new Vecteur(new Coord(500,800), new Coord(700, 800)), ChargeImage.cible, 1, 0));
        /*ciblesActives.add(new Cible(new Vecteur(new Coord(500,100), new Coord(500, 100)), ChargeImage.cible, 1, 0));
        ciblesActives.add(new Cible(new Vecteur(new Coord(600,100), new Coord(600, 100)), ChargeImage.cible, 1, 0));
        ciblesActives.add(new Cible(new Vecteur(new Coord(700,100), new Coord(700, 100)), ChargeImage.cible, 1, 0));
        ciblesActives.add(new Cible(new Vecteur(new Coord(800,100), new Coord(800, 100)), ChargeImage.cible, 1, 0));
        ciblesActives.add(new Cible(new Vecteur(new Coord(100,400), new Coord(400, 400)), ChargeImage.cible, 1, 0));
        ciblesActives.add(new Cible(new Vecteur(new Coord(100,700), new Coord(400, 700)), ChargeImage.cible, 1, 0));
        */
    }

    /**
     * Fonction update(), qui met à jour le model du jeu, elle sera appelée dans le timer de rafraichissement
     * 
     * doit : 
     *  -mettre en place les déplacements (appeler les fonctions de déplacements sur tout les objets)
     *  -
     */ 
    public void update() {
        for(int i = 0; i < couteauxActifs.size(); i++) {
            //déplace les couteaux (mise à jour des coord)
            couteauxActifs.get(i).addRotation();
            couteauxActifs.get(i).deplacementEnVecteur(this);
            for(int j = 0; j < ciblesActives.size(); j++) {
                //vérifie les collisions couteau/cible
                if(couteauxActifs.size()>i && Objet.collision(couteauxActifs.get(i), ciblesActives.get(j), this)){
                    i--;
                    break;
                }
            }
        }
        for(int i = 0; i < ciblesActives.size(); i++) {
            //déplace les cibles
            ciblesActives.get(i).deplacementEnVecteur(this);
        }
    }
}
