package src.model;
import src.model.Entite.AncestorEntity;
import src.model.Entite.Target;
import src.view.Board;
import src.view.LoadImage;

import java.util.ArrayList;
import java.util.List;


/**
 * The Class representing the solo mode levels
 */
public class Level {
    private int levelNum;       //correspond au numero attribué au level
    private List<Target> targets;   //liste des cibles présentes dans le niveau
    private final boolean isBoss;
    private final int typeDeplacement;
    private final int vitesse;

    public Level(int levelNum, boolean isBoss, int typeDeplacement, int vitesse){
            this.levelNum = levelNum;
            this.targets = new ArrayList<Target>();
            this.isBoss = isBoss;
            this.typeDeplacement=typeDeplacement;
            this.vitesse=vitesse;
    }

    public int getLevelNum(){
        return this.levelNum;
    }

    public List<Target> getTargets(){
        return this.targets;
    }

    public void removeTarget(Target c) {
        this.targets.remove(c);
    }

    /**
     * places the targets at random position in a predefined zone going from initX to endX on the abscissa and initY to endY on the ordinate
     * @param initX the start of the zone at x
     * @param endX the end of the zone at x
     * @param initY the start of the zone at y
     * @param endY the end of the zone at y
     */
    public void addRandomTargets(int initX, int endX, int initY, int endY) {
        Coord tempCoord = new Coord(GameState.getRandomNumber(initX, endX), GameState.getRandomNumber(initY, endY));
        switch (typeDeplacement) {
            case 0 : // no movement
                targets.add(new Target(new Straight(tempCoord.clone(), tempCoord.clone()), LoadImage.cible, Integer.valueOf(vitesse), 0, 1, 0, null));
                break;
            case 1 : // straight movement
                targets.add(new Target(GameState.randomStraight(initX, endX, initY, endY), LoadImage.cible, Integer.valueOf(vitesse), AncestorEntity.straightDeplacement, 1, 0, null));
                break;
            case 2 : //curved movement
                targets.add(new Target(GameState.randomStraight(initX, endX, initY, endY), LoadImage.cible, Integer.valueOf(vitesse), (int)Math.round(Math.random()+1), 1, 0, null));
                break;
            default:
                targets.add(new Target(new Straight(tempCoord.clone(), tempCoord.clone()), LoadImage.cible, Integer.valueOf(vitesse), 0, 1, 0, null));
                break;
        }
    }

    /**
     * add a boss to the current list of target
     */
    public void addBoss(){
        targets.add(Target.Boss1.clone());
    }

    /**
     * 
     * @return true if all targets have been destroyed
     */
    public boolean levelCleared(){
        return this.targets.isEmpty();
    }

    public void clearTarget(){
        targets.clear();
    }

    /**
     * places all targets of the current level in zones depending on the number of targets to place (only for solo mode)
     */
    public void reRandom(){
        int taille = targets.size();
        int sizeZone = (int)Board.tailleEcran.getWidth()/Math.max(Integer.valueOf(taille),1);
        int initX = (int)((Board.tailleEcran.getWidth()/15.36)/2);
        int initY = (int)(Board.tailleEcran.getHeight()/8.64); 
        int endX=sizeZone;
        int endY=(int)Board.tailleEcran.getHeight()/2;

        targets.clear();
        ListLevel.testEndX.clear();
        ListLevel.testInitX.clear();
        if (isBoss){
            addBoss();
        } else {
            for (int i=0; i<Integer.valueOf(taille); i++){
                ListLevel.testInitX.add(initX);
                ListLevel.testEndX.add(endX);
                addRandomTargets(initX, endX, initY, endY);
                initX+=sizeZone;
                endX+=sizeZone-(int)((Board.tailleEcran.getWidth()/15.36)/2);
            }
        }
    }

}
