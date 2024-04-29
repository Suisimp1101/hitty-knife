package src.model;
import src.model.Entite.AncestorEntity;
import src.model.Entite.Target;
import src.view.LoadImage;

import java.util.ArrayList;
import java.util.List;

public class Level {
    // d'avoir une liste de level sur laquelle on bouclera h24 jusqua que l'user perde ou quitte (ou a la limite quand il atteind un certain nombre de point)
    // La classe level contiendra l'information de toute les cibles présent dans le level et de leurs comportements (vitesse et trajectoire différentes)
    // les levels doivent etre exprimés sous forme de fichier

    //


    private int levelNum;       //correspond au numero attribué au level
    private List<Target> targets;   //liste des cibles présentes dans le niveau

    public Level(int levelNum){
            this.levelNum = levelNum;
            this.targets = new ArrayList<Target>();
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

    public void addRandomTargets(int typeDeplacement, int vitesse, int initX, int endX, int initY, int endY) {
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
            default:
                targets.add(new Target(new Straight(tempCoord.clone(), tempCoord.clone()), LoadImage.cible, Integer.valueOf(vitesse), 0, 1, 0, null));
                break;
        }
    }

    public void addBoss(){
        targets.add(Target.Boss1.clone());
    }
    public boolean levelCleared(){
        return this.targets.isEmpty();
    }

    public void clearTarget(){
        targets.clear();
    }


}
