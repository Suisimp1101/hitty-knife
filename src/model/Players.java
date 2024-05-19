package src.model;

import src.model.Entite.Knife;
import src.view.BetterColor;
import src.view.Particle;

/**
 * class representing the player and his information
 */
public class Players {
    private int score;
    private int combo;
    private int lives;
    private Knife knife;
    private int playerNumber;
    private int currency;
    private Particle particle;
    private BetterColor color;


    public Players(int score, int combo, int lives){
        this.score=score;
        this.combo=combo;
        this.lives=lives;
    }


    public BetterColor getColor(){
        return color;
    }
    public void setColor(BetterColor c){
        color = c;
    }
    public Particle getParticle(){
        return particle;
    }
    public void setParticle(Particle p){
        particle = p;
    }
    public int getScore() {
        return score;
    }
    public void setScore(int score) {
        this.score = score;
    }
    public int getCombo() {
        return combo;
    }
    public void setCombo(int combo) {
        this.combo = combo;
    }
    public int getLives() {
        return lives;
    }
    public void setLives(int lives) {
        this.lives = lives;
    }
    public Knife getKnife() {
        return knife;
    }
    public void setKnife(Knife knife){
        this.knife = knife;
        playerNumber = knife.getPlayerNumber();
        knife.setOwner(this);
    }
    public void incrementCombo(int x){
        combo+=x;
    }
    public void incrementScore(int x){
        score+=x;
    }
    public int getPlayerNumber(){
        return playerNumber;
    }
    public void incrementLives(int x){
        lives += x;
    }
    
    public int getCurrency() {
        return currency;
    }
    public void setCurrency(int c) {
        currency = c;
    }
    public void incrementCurrency(int x){
        currency += x;
    }
}
