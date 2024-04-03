package src.model;
import java.util.List;

import src.model.Level;
 

public enum Stage { 
    ONE(Level.Level1_1, Level.Level1_2, Level.Level1_3), TWO(Level.Level2_1, Level.Level2_2, Level.Level2_3), THREE(Level.Level3_1, Level.Level3_2, Level.Level3_3);
    private List<Level> levels;
    
    private Stage(Level level1 , Level level2, Level level3){
        this.levels.add(level1);
        this.levels.add(level2);
        this.levels.add(level3);
    }

    public Level getActualLevel(int indice){
        return this.levels.get(0);
    }

    public boolean stageCleared(){
        return this.levels.isEmpty();
    }

}

