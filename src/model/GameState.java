package src.model;

import java.util.ArrayList;

import src.model.Entite.Target;
import src.model.Entite.Knife;
import src.model.Entite.Unit;
import src.view.LoadImage;

public class GameState {
    private int[] score;
    private int[] combo;
    private int[] money;
    private int[] lives;
    private int level;
    private GameMode gameMode;
    private static ArrayList<Knife> couteauxActifs;
    private static ArrayList<Target> ciblesActives;

    public static ArrayList<Knife> getCouteauActif() {
        return couteauxActifs;
    }

    public GameMode getGameMode(){
        return gameMode;
    }

    /**
     * Adds knives in hand
     * @param c : an array of Knives to add in-game
     */
    public static void addKnives(Knife... c) {
        for(int i = 0; i < c.length; i++) {
            couteauxActifs.add(c[i]);
        }
    }

    /**
     * Removes a knife from the list
     * @param c : the removed knife
     */
    public static void removeKnife(Knife c) {
        couteauxActifs.remove(c);
    }

    public static ArrayList<Target> getCiblesActives() {
        return ciblesActives;
    }

    /**
     * Adds targets in game
     * @param c : an array of Targets to add in-game
     */
    public void addTargets(Target... c) {
        for(int i = 0; i < c.length; i++) {
            ciblesActives.add(c[i]);
        }
    }

    /**
     * Removes a target from the list
     * @param c : the destroyed target
     */
    public static void removeTarget(Target c) {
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
    public int[] getScore() {
        return score;
    }

    /**
     * 
     * sets score to @param n
     */
    public void setScore(int n, int i){
        score[i] = n;
    }

    /**
     * 
     * @return the actual combo
     */
    public int[] getCombo() {
        return combo;
    }

    /**
     * 
     * sets combo to @param n
     */
    public void setCombo(int n, int i){
        combo[i] = n;
    }

    /**
     * 
     * @return the actual money
     */
    public int[] getMoney() {
        return money;
    }

    /**
     *
     * @return the actual level
     */
    public int getLevel() { return level; }

    /**
     *
     * sets level to @param lvl
     */
    public void setLevel(int lvl) { level = lvl; }

    /**
     * 
     * sets money to @param n
     */
    public void setMoney(int n, int i){
        money[i] = n;
    }

    public GameState (GameMode mode) {
        gameMode = mode;
        score = new int[mode.getNbKnife()];
        combo = new int[mode.getNbKnife()];
        money = new int[mode.getNbKnife()];
        lives = new int[mode.getNbKnife()];
        for (int i = 0; i<lives.length; i++){
            lives[i] = mode.getLives();
        }
        couteauxActifs = new ArrayList<Knife>();
        ciblesActives = new ArrayList<Target>();
        switch(mode.getNbKnife()) {
            case 1 :

                couteauxActifs.add(new Knife(mode.getOriginsVect()[0].clone(), LoadImage.couteau, 2, 2, 0, this));
                break;
            case 2 :
                couteauxActifs.add(new Knife(mode.getOriginsVect()[0].clone(), LoadImage.redKnife, 2, 2, 0, this));
                couteauxActifs.add(new Knife(mode.getOriginsVect()[1].clone(), LoadImage.blueKnife, 2, 2, 1, this));
                Target.initialiseGoldenTarget(this);
                break;
        }
        switch(mode) { // permet de définir les cibles
            case SOLO :
                level = 0;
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
            couteauxActifs.get(i).deplacementBezier();
            //couteauxActifs.get(i).deplacementBezier(this);
            for(int j = 0; j < ciblesActives.size(); j++) {
                //vérifie les collisions couteau/cible
                if(Unit.collision(couteauxActifs.get(i), ciblesActives.get(j), this)){
                    CollisionCouteauCible(couteauxActifs.get(i) , ciblesActives.get(j));
                    ciblesActives.get(j).targetCollision();
                    j--;
                    couteauxActifs.get(i).knifeCollision();
                }
            }
            for(int j = 0; j < couteauxActifs.size(); j++) {
                //vérifie les collisions couteau/couteau
                if(Unit.collision(couteauxActifs.get(i), couteauxActifs.get(j), this)
                        && !(couteauxActifs.get(i).isRotating()) && !(couteauxActifs.get(j).isRotating())){
                    if(i!=j){
                        couteauxActifs.get(i).knifeCollision();
                        couteauxActifs.get(j).knifeCollision();
                    }
                }
            }
        }
        for(int i = 0; i < ciblesActives.size(); i++) {
            //déplace les cibles
            ciblesActives.get(i).deplacementBezier();
        }
        Target.newTargets(this);
    }
    
    public void partielUpdate(){
        for (int i=0; i<couteauxActifs.size(); i++){
            couteauxActifs.get(i).addRotation();
        }
    }


    public static int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }

    public void CollisionCouteauCible(Knife k , Target t) {
        switch (getGameMode()) {
            case SOLO : this.setCombo(this.getCombo()[k.getPlayerNumber()]+1, k.getPlayerNumber());
                this.setScore(this.getCombo()[k.getPlayerNumber()]>3 ? this.getScore()[k.getPlayerNumber()]+2+this.getCombo()[k.getPlayerNumber()]*2 : this.getScore()[k.getPlayerNumber()]+this.getCombo()[k.getPlayerNumber()], k.getPlayerNumber());
                this.setMoney(this.getMoney()[k.getPlayerNumber()]+10, k.getPlayerNumber());
                break;
            case VERSUS : if (k.getPlayerNumber() == t.getPlayerNumber()){
                this.setCombo(this.getCombo()[k.getPlayerNumber()]+1, k.getPlayerNumber());
                this.setScore(this.getCombo()[k.getPlayerNumber()]>3 ? this.getScore()[k.getPlayerNumber()]+2+this.getCombo()[k.getPlayerNumber()]*2 : this.getScore()[k.getPlayerNumber()]+this.getCombo()[k.getPlayerNumber()], k.getPlayerNumber());
            } else if (t.getPlayerNumber() == -1){
                this.setCombo(this.getCombo()[k.getPlayerNumber()]+1, k.getPlayerNumber());
                this.setScore(this.getCombo()[k.getPlayerNumber()]*10 + this.getScore()[k.getPlayerNumber()], k.getPlayerNumber());
            } else {
                this.setCombo(0, k.getPlayerNumber());
                this.setScore(this.getScore()[k.getPlayerNumber()] - 2, k.getPlayerNumber());
            }
        }
    }
    
    public boolean getFinished(){
        for(int i=0;i<couteauxActifs.size();i++){
            if(getLives(i)>0){
                return false;
            }
        }
        return true;
    }
}
