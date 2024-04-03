package src.model;
import src.model.Entite.Target;

import java.util.ArrayList;
import java.util.List;

public class Level {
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


    public static Level Level1_1 = new Level(1);
    public static Level Level1_2 = new Level(2);
    public static Level Level1_3 = new Level(3);
    public static Level Level2_1 = new Level(1);
    public static Level Level2_2 = new Level(2);
    public static Level Level2_3 = new Level(3);
    public static Level Level3_1 = new Level(1);
    public static Level Level3_2 = new Level(2);
    public static Level Level3_3 = new Level(3);

}
