package src.model;

import java.util.ArrayList;

import src.model.Entite.Target;
import src.model.Entite.Knife;
import src.model.Entite.AncestorEntity;
import src.view.Board;
import src.view.LoadImage;

public class GameState {
    private int[] score;
    private int[] combo;
    private int[] money;
    private int[] lives;
    private int level;
    private GameMode gameMode;
    private ArrayList<Knife> couteauxActifs;
    private ArrayList<Target> ciblesActives;

    public ArrayList<Knife> getCouteauActif() {
        return couteauxActifs;
    }

    public GameMode getGameMode(){
        return gameMode;
    }

    /**
     * Adds knives in hand
     * @param c : an array of Knives to add in-game
     */
    public void addKnives(Knife... c) {
        for(Knife k : c) {
            couteauxActifs.add(k);
        }
    }

    /**
     * Removes a knife from the list
     * @param c : the removed knife
     */
    public void removeKnife(Knife c) {
        couteauxActifs.remove(c);
    }

    public ArrayList<Target> getCiblesActives() {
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
    public void removeTarget(Target c) {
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

        switch(mode) { // permet de définir les cibles
            case SOLO :
                level = 0;
                couteauxActifs.add(new Knife(mode.getOriginsVect()[0].clone(), LoadImage.couteau, 2, 2, 0, this));
                break;

            case COOP :
                level = 0;
                couteauxActifs.add(new Knife(mode.getOriginsVect()[0].clone(), LoadImage.redKnife, 2, 2, 0, this));
                couteauxActifs.add(new Knife(mode.getOriginsVect()[1].clone(), LoadImage.blueKnife, 2, 2, 1, this));
                break;

            case VERSUS :
                couteauxActifs.add(new Knife(mode.getOriginsVect()[0].clone(), LoadImage.redKnife, 2, 2, 0, this));
                couteauxActifs.add(new Knife(mode.getOriginsVect()[1].clone(), LoadImage.blueKnife, 2, 2, 1, this));
                Target.initialiseGoldenTarget(this);
                break;

            case FOLLOWMODE :
                //Pas encore implémenter
                /*
                 * Idées d'implémentations (seulement pour le GameState) :
                 */
                Knife followModeKnife = new Knife(mode.getOriginsVect()[0].clone(), LoadImage.couteau, 2, 2, 0, this);
                followModeKnife.stopRotation();
                couteauxActifs.add(followModeKnife);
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
                if(AncestorEntity.collision(couteauxActifs.get(i), ciblesActives.get(j))){
                    CollisionCouteauCible(couteauxActifs.get(i) , ciblesActives.get(j));
                    ciblesActives.get(j).targetCollision();
                    j--;
                    couteauxActifs.get(i).knifeCollision();
                }
            }
            for(int j = 0; j < couteauxActifs.size(); j++) {
                //vérifie les collisions couteau/couteau
                if(AncestorEntity.collision(couteauxActifs.get(i), couteauxActifs.get(j))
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
        newTargets();
    }
    
    public void partielUpdate(){
        for (int i=0; i<couteauxActifs.size(); i++){
            couteauxActifs.get(i).addRotation();
        }
    }

    public static int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }

    public int selectTargetTwoPlayer() {
        int player1 = 0;
        int player2 = 0;
        for(Target t : getCiblesActives()) {
            if(t.getPlayerNumber() == 0) {
                player1++;
            } else if(t.getPlayerNumber() == 1){
                player2++;
            }
        }
        if (player1 > player2 || getCiblesActives().isEmpty() || (player1 == player2 && player1 == 0)) {
            return 1;
        } if (player1 < player2) {
            return 0;
        } else {
            return -1;
        }
    }

    public void spawnTarget(int x1 , int x2 , int y1 , int y2){
        int x = getRandomNumber(x1,x2);
        int y = getRandomNumber(y1,y2);
        int xbis = getRandomNumber(x1,x2);
        int ybis = getRandomNumber(y1,y2);
        Coord pos1 = new Coord(x,y);
        Coord pos2 = new Coord(xbis,ybis);
        Target newTarget;
        switch(getGameMode()) {
            case VERSUS :
                newTarget = Target.initialiseTarget(selectTargetTwoPlayer(), new Vector(pos1.clone(), pos2.clone()));
                newTarget.setGameState(this);
                addTargets(newTarget);
                break;

            case SOLO :
                newTarget = Target.initialiseTarget(0, new Vector(pos1.clone(), pos2.clone()));
                newTarget.setGameState(this);
                addTargets(newTarget);
                break;

            case COOP :
                newTarget = Target.initialiseTarget(-1, new Vector(pos1.clone(), pos2.clone()));
                newTarget.setGameState(this);
                addTargets(newTarget);
                break;
                //Rajouter le mode FOLLOW

        }
    }

    public void newTargets(){
        switch(getGameMode()){
            case SOLO :
                if(getCiblesActives().isEmpty()){
                    setLevel(getLevel()+1);
                    if(getLevel()%3!=0){
                        if(getLevel()%3==1){
                            setLives(0,3);
                        }
                        for(int i = 0 ; i<3 ; i++){
                            spawnTarget(100+i*((int) Board.tailleEcran.getWidth()/3),(i+1)*((int) Board.tailleEcran.getWidth()/3) - 100,100, (int) Board.tailleEcran.getHeight()/2-100);
                        }
                        if(getLevel()%3==2){
                            for(int i = 0 ; i<3 ; i++){
                                if(i!=1){
                                    spawnTarget(100+i*((int) Board.tailleEcran.getWidth()/3), (i+1)*((int) Board.tailleEcran.getWidth()/3) - 100,(int) Board.tailleEcran.getHeight()/2 +100, (int) Board.tailleEcran.getHeight() -100);
                                }
                            }
                        }
                    }
                    else{
                        Target boss = Target.Boss1.clone();
                        boss.setGameState(this);
                        addTargets(boss);
                    }
                }
                break;

            case COOP :
                if(getCiblesActives().size()<1){
                    spawnTarget(100,(int) Board.tailleEcran.getWidth() - 100,50, (int) Board.tailleEcran.getHeight()/2-300);
                }
                break;

            case VERSUS :
                if(getCiblesActives().size()<3){
                    switch(selectTargetTwoPlayer()){
                        case 0 : spawnTarget(100,(int) Board.tailleEcran.getWidth()/3 - 100,50, (int) Board.tailleEcran.getHeight()/2-300);break;
                        case 1 : spawnTarget((2*(int) Board.tailleEcran.getWidth())/3 - 100,(int) Board.tailleEcran.getWidth() - 100,50, (int) Board.tailleEcran.getHeight()/2-300);break;
                        case -1 : break;
                    }
                }
                break;

            case FOLLOWMODE:
                /*
                 * A CHANGER EN UN MODE OU LES CIBLES APPARAISSENT ET DISPARAISSENT
                 */
                if(getCiblesActives().isEmpty()){
                    setLevel(getLevel()+1);
                    if(getLevel()%3!=0){
                        if(getLevel()%3==1){
                            setLives(0,3);
                        }
                        for(int i = 0 ; i<3 ; i++){
                            spawnTarget(100+i*((int) Board.tailleEcran.getWidth()/3),(i+1)*((int) Board.tailleEcran.getWidth()/3) - 100,100, (int) Board.tailleEcran.getHeight()/2-100);
                        }
                        if(getLevel()%3==2){
                            for(int i = 0 ; i<3 ; i++){
                                if(i!=1){
                                    spawnTarget(100+i*((int) Board.tailleEcran.getWidth()/3), (i+1)*((int) Board.tailleEcran.getWidth()/3) - 100,(int) Board.tailleEcran.getHeight()/2 +100, (int) Board.tailleEcran.getHeight() -100);
                                }
                            }
                        }
                    }
                    else{
                        Target boss = Target.Boss1.clone();
                        boss.setGameState(this);
                        addTargets(boss);
                    }
                }
                break;
        }
    }

    public void CollisionCouteauCible(Knife k , Target t) {
        switch (getGameMode()) {
            case SOLO :
                this.setCombo(this.getCombo()[k.getPlayerNumber()]+1, k.getPlayerNumber());
                this.setScore(this.getCombo()[k.getPlayerNumber()]>3 ? this.getScore()[k.getPlayerNumber()]+2+this.getCombo()[k.getPlayerNumber()]*2 : this.getScore()[k.getPlayerNumber()]+this.getCombo()[k.getPlayerNumber()], k.getPlayerNumber());
                this.setMoney(this.getMoney()[k.getPlayerNumber()]+10, k.getPlayerNumber());
                break;

            case COOP :
                this.setCombo(this.getCombo()[k.getPlayerNumber()]+1, k.getPlayerNumber());
                this.setScore(this.getCombo()[k.getPlayerNumber()]*10 + this.getScore()[k.getPlayerNumber()], k.getPlayerNumber());
                break;

            case VERSUS :
                if (k.getPlayerNumber() == t.getPlayerNumber()){
                    this.setCombo(this.getCombo()[k.getPlayerNumber()]+1, k.getPlayerNumber());
                    this.setScore(this.getCombo()[k.getPlayerNumber()]>3 ? this.getScore()[k.getPlayerNumber()]+2+this.getCombo()[k.getPlayerNumber()]*2 : this.getScore()[k.getPlayerNumber()]+this.getCombo()[k.getPlayerNumber()], k.getPlayerNumber());
                } else if (t.getPlayerNumber() == -1){
                    this.setCombo(this.getCombo()[k.getPlayerNumber()]+1, k.getPlayerNumber());
                    this.setScore(this.getCombo()[k.getPlayerNumber()]*10 + this.getScore()[k.getPlayerNumber()], k.getPlayerNumber());
                } else {
                    this.setCombo(0, k.getPlayerNumber());
                    this.setScore(this.getScore()[k.getPlayerNumber()] - 2, k.getPlayerNumber());
                }
                break;
            
            case FOLLOWMODE :
                break;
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
