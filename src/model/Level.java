package src.model;
import src.model.Entite.Target;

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

    public void addTargets(Target... c) {
        for(int i = 0; i < c.length; i++) {
            this.targets.add(c[i]);
        }
    }

    public boolean levelCleared(){
        return this.targets.isEmpty();
    }

    public void clearTarget(){
        targets.clear();
    }


}
