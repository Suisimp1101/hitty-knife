package src.model;

/*
 * Enumération contenant les informations des différents mode de jeu :
 *      - Solo -> jeu de base
 *      - Coop -> jeu de base mais avec deux couteaux controlable chacun par un joueur et qui se détruise si ils s'entrechoque
 *      - Versus -> pareil qu'en Coop sauf que chacun a des cibles de couleurs différentes si tu détruit la cible de ta couleur +5pts, si tu détruis la cible de la couleur de ton adversaire +1pts
 *      - FollowMode -> le couteau suit la souris
 */
public enum ModeJeu {
    SOLO(1), COOP(2), VERSUS(2), FOLLOWMODE(1);

    private ModeJeu(int nbCut){
    }

    public enum Map {
    }
}
