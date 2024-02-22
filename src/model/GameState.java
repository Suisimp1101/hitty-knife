package src.model;

import java.util.ArrayList;

import src.model.Entite.Cible;
import src.model.Entite.Couteau;
import src.model.Entite.Objet;
import src.view.ChargeImage;

public class GameState {
    private int score;
    private int combo;
    private int money;
    int[] lives = new int[2];
    private final Vecteur vecteurSpawn1 = new Vecteur(new Coord(800, 700),new Coord(800, 500));
    private static ArrayList<Couteau> couteauxActifs;
    private static ArrayList<Cible> ciblesActives;

    public Vecteur getVecteurSpawn1(){
        return vecteurSpawn1;
    }

    public static ArrayList<Couteau> getCouteauActif() {
        return couteauxActifs;
    }

    /**
     * Adds knives in hand
     * @param c : an array of Knives to add in-game
     */
    public static void addKnives(Couteau... c) {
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

    public static ArrayList<Cible> getCiblesActives() {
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
     * @return player's i remaining lives
     */
    public int getLives(int i){
        return lives[i];
    }

    /**
     * 
     * @param i player's number
     * @param n new number of lives
     */
    public void setLives(int i , int n){
        lives[i] = n;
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
     * @return the actual money
     */
    public int getMoney() {
        return money;
    }

    /**
     * 
     * sets money to @param n
     */
    public void setMoney(int n){
        money = n;
    }

    public GameState (ModeJeu mode) {
        switch(mode) {
            case SOLO :
                score = 0;
                combo = 0;
                money = 0;
                lives[0] = 3;
                couteauxActifs = new ArrayList<Couteau>();
                ciblesActives = new ArrayList<Cible>();

                //Ajout de couteaux dans la liste en fonction des vies
                //Les vies ne sont pas encore implémentées        

                couteauxActifs.add(new Couteau(vecteurSpawn1.clone(), ChargeImage.couteau, 5, 5,0));

                for(int i = 0; i < 10; i++) {
                    /* Place des cibles immobiles aléatoirement
                     * Problèmes : - peut être placé sur le spawn de couteaux
                     *             - peut être superpositionné à d'autres cibles
                     */
                    ciblesActives.add(Cible.randomMotionlessTarget());
                }
                break;

            case COOP :
                //Pas encore implémenter
                /*
                 * Idées d'implémentations (seulement pour le GameState) :
                 * Doit pouvoir contenir 2 listes de couteaux et 2 listes de cibles (respectives aux joueurs)
                 */
                break;

            case VERSUS :
                //Pas encore implémenter
                /*
                 * Idées d'implémentations (seulement pour le GameState) :
                 * Doit pouvoir contenir 2 listes de couteaux et 2 listes de cibles (respectives aux joueurs)
                 * Système de points différent du jeu solo
                 */
                break;

            case FOLLOWMODE :
                //Pas encore implémenter
                /*
                 * Idées d'implémentations (seulement pour le GameState) :
                 */
                break;
        }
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

    public static int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }
}
