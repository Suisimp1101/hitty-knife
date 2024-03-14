package src.model;

import src.view.Board;
import src.view.LoadImage;
import src.view.Window;

/*
 * Enumération contenant les informations des différents mode de jeu :
 *      - Solo -> jeu de base
 *      - Coop -> jeu de base mais avec deux couteaux controlable chacun par un joueur et qui se détruise si ils s'entrechoque
 *      - Versus -> pareil qu'en Coop sauf que chacun a des cibles de couleurs différentes si tu détruit la cible de ta couleur +5pts, si tu détruis la cible de la couleur de ton adversaire +1pts
 *      - FollowMode -> le couteau suit la souris
 * 
 *      Chaque mode de jeu est parametré par son nombre de joueur(nbKnife) et le nombre de vie par joueur(lives). (Chaque mode de jeu peuvent avoir un nombre de vie personnalisé)
 */
public enum GameMode {
    SOLO(1, 3), COOP(2, 3), VERSUS(2, 3), FOLLOWMODE(1, 3);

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
