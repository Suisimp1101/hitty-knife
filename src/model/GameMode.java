package src.model;

import src.view.Board;
import src.view.LoadImage;

/**
 * List containing information about the different game modes:
 * - Single player -> base game
 * - Coop -> basic game but with two knives each controllable by a player and which are destroyed if they collide
 * - Versus -> the same as in Coop except that everyone has targets of different colors if you destroy the target of your color +5pts, if you destroy the target of your opponent's color +1pts
 * - FollowMode -> the knife follows the mouse
 *
 * Each game mode is configured by its number of players (nbKnife) and the number of lives per player (lives). (Each game mode can have a custom number of lives)
 */
public enum GameMode {
    SOLO(1, 3), COOP(2, 6), VERSUS(2, 3), FOLLOWMODE(1, 3);
    private int nbKnife;
    private int lives;
    private Straight[] OriginVect; // Liste contenant le vecteur original des couteaux (permettant de correctement et facilement replacer le couteau après sa destruction)

    private GameMode(int nbKnife, int lives){
        this.nbKnife=nbKnife;
        this.lives = lives;
        OriginVect = new Straight[nbKnife];
        if (nbKnife == 1){
            OriginVect[0] = new Straight(new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getHeight()), new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getWidth()*3));
        } else if (nbKnife == 2) {
            OriginVect[0] = new Straight(new Coord((int) Board.tailleEcran.getWidth()/4-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getHeight()), new Coord((int) Board.tailleEcran.getWidth()/4-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getWidth()*3));
            OriginVect[1] = new Straight(new Coord((int) (Board.tailleEcran.getWidth()/4)*3-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getHeight()), new Coord((int) (Board.tailleEcran.getWidth()/4)*3-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getWidth()*3));
        }
    }

    public Straight[] getOriginsVect(){
        return OriginVect;
    }

    public int getNbKnife(){
        return nbKnife;
    }
    
    public int getLives(){
        return lives;
    }
}
