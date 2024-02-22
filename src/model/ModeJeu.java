package src.model;

import src.view.Board;
import src.view.ChargeImage;
import src.view.Fenetre;

/*
 * Enumération contenant les informations des différents mode de jeu :
 *      - Solo -> jeu de base
 *      - Coop -> jeu de base mais avec deux couteaux controlable chacun par un joueur et qui se détruise si ils s'entrechoque
 *      - Versus -> pareil qu'en Coop sauf que chacun a des cibles de couleurs différentes si tu détruit la cible de ta couleur +5pts, si tu détruis la cible de la couleur de ton adversaire +1pts
 *      - FollowMode -> le couteau suit la souris
 */
public enum ModeJeu {
    SOLO(1), COOP(2), VERSUS(2), FOLLOWMODE(1);
    int nbKnife;
    Vecteur[] OriginVect;
    private ModeJeu(int nbKnife){
        this.nbKnife=nbKnife;
        OriginVect = new Vecteur[nbKnife];
        if (nbKnife == 1){
            OriginVect[0] = new Vecteur(new Coord((int) Board.tailleEcran.getWidth()/2-ChargeImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-ChargeImage.couteau.getSprite().getHeight()), new Coord((int) Board.tailleEcran.getWidth()/2-ChargeImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-ChargeImage.couteau.getSprite().getHeight()*3));
        } else if (nbKnife == 2) {
            OriginVect[0] = new Vecteur(new Coord((int) Board.tailleEcran.getWidth()/4-ChargeImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-ChargeImage.couteau.getSprite().getHeight()), new Coord((int) Board.tailleEcran.getWidth()/4-ChargeImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-ChargeImage.couteau.getSprite().getHeight()*3));
            OriginVect[1] = new Vecteur(new Coord((int) (Board.tailleEcran.getWidth()/4)*3-ChargeImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-ChargeImage.couteau.getSprite().getHeight()), new Coord((int) (Board.tailleEcran.getWidth()/4)*3-ChargeImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-ChargeImage.couteau.getSprite().getHeight()*3));
        }
    }

    public enum Map {
    }
}
