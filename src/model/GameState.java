package src.model;

import java.util.ArrayList;

import src.model.Entite.Target;
import src.model.Entite.Knife;
import src.model.Entite.Unit;
import src.view.LoadImage;

public class GameState {
    private int level;
    private Players[] actualPlayers;
    private GameMode gameMode;
    private static ArrayList<Target> ciblesActives;


    public GameMode getGameMode(){
        return gameMode;
    }

    public Players[] getPlayers(){
        return actualPlayers;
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
     * @return the actual level
     */
    public int getLevel() { return level; }

    /**
     *
     * sets level to @param lvl
     */
    public void setLevel(int lvl) { level = lvl; }


    public GameState (GameMode mode) {
        gameMode = mode;
        ciblesActives = new ArrayList<Target>();

        actualPlayers = new Players[gameMode.getNbKnife()];
        for (int i=0; i<gameMode.getNbKnife(); i++){
            actualPlayers[i] = new Players(0, 0, mode.getLives());
        }


        switch(mode.getNbKnife()) {
            case 1 :
                Knife k = new Knife(mode.getOriginsVect()[0].clone(), LoadImage.couteau, 2, 2, 0, this);
                actualPlayers[0].setKnife(k);
                break;
            case 2 :
                Knife k1 = new Knife(mode.getOriginsVect()[0].clone(), LoadImage.redKnife, 2, 2, 0, this);
                Knife k2 = new Knife(mode.getOriginsVect()[1].clone(), LoadImage.blueKnife, 2, 2, 1, this);
                actualPlayers[0].setKnife(k1);
                actualPlayers[1].setKnife(k2);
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
        for(int i = 0; i < actualPlayers.length; i++) {
            //déplace les couteaux (mise à jour des coord)
            actualPlayers[i].getKnife().addRotation();
            actualPlayers[i].getKnife().deplacementBezier();
            //couteauxActifs.get(i).deplacementBezier(this);
            for(int j = 0; j < ciblesActives.size(); j++) {
                //vérifie les collisions couteau/cible
                if(Unit.collision(actualPlayers[i].getKnife(), ciblesActives.get(j))){
                    CollisionCouteauCible(actualPlayers[i] , ciblesActives.get(j));
                    ciblesActives.get(j).targetCollision();
                    j--;
                    actualPlayers[i].getKnife().knifeCollision();
                }
            }
            for(int j = 0; j < actualPlayers.length; j++) {
                //vérifie les collisions couteau/couteau
                if(Unit.collision(actualPlayers[i].getKnife(), actualPlayers[j].getKnife())){
                    if(i!=j){
                        actualPlayers[i].getKnife().knifeCollision();
                        actualPlayers[j].getKnife().knifeCollision();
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
    

    /*
     * function allowing only a small part of the game to be updated (used for the slow motion effect when destroying a target)
     */
    public void partielUpdate(){
        for (Players p : actualPlayers){
            p.getKnife().addRotation();
        }
    }


    public static int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }

    public void CollisionCouteauCible(Players p , Target t) {
        switch (getGameMode()) {
            case SOLO:
                p.incrementCombo(1);
                p.incrementScore(p.getCombo()>3 ? 2+p.getCombo()*2 : p.getCombo());
                break;
            case VERSUS:
                if (p.getPlayerNumber() == t.getPlayerNumber()){
                    p.incrementCombo(1);
                    p.incrementScore(p.getCombo()>3 ? 2+p.getCombo()*2 : p.getCombo());
                } else if (t.getPlayerNumber() == -1){
                    p.incrementCombo(1);
                    p.incrementScore(p.getCombo()*4);
                } else {
                    p.setCombo(0);
                    p.incrementScore(-2);
                }
                break;
        }
    }
    

    public boolean getFinished(){
        for (Players p:actualPlayers){
            if (p.getLives()>0){
                return false;
            }
        }
        return true;
    }
    

}
