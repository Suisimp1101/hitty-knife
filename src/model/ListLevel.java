package src.model;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;
import src.model.Entite.AncestorEntity;
import src.model.Entite.Target;
import src.view.Board;
import src.view.LoadImage;

public class ListLevel {
    public static String levelFilePath = src.view.Window.BASE+"Levels";
    private ArrayList<Level> listLevel = new ArrayList<Level>();
    private int actualLevel;

    public ListLevel(){
        actualLevel = 0;
    
        try{
            Scanner scan = new Scanner(new FileInputStream(levelFilePath));
            scan.nextLine(); // do not delete, it allows you to ignore the first line of explanation of the Level file
            
            String[] line; // list containing information on the number of targets(pos 0), their movement type (pos 1) and movement speed (pos 2)
            while(scan.hasNextLine()){
                line = scan.nextLine().split("||");
                Level tempLevel = new Level(listLevel.size()+1);

                int initX=(int)(Board.tailleEcran.getWidth()/19.2); int initY=(int) (Board.tailleEcran.getHeight()/10.8); int endX=0; int endY=(int)(2.45); int sizeZone= (int)Board.tailleEcran.getWidth()/Integer.valueOf(line[0]);
                
                switch (Integer.valueOf(line[1])) {
                    case 0: // no movement
                        for (int i = 0; i<Integer.valueOf(line[0]); i++){ // target spawn
                            Coord tempCoord = new Coord(GameState.getRandomNumber(initX, endX), GameState.getRandomNumber(initY, endY));
                            tempLevel.addTargets(new Target(new Straight(tempCoord.clone(), tempCoord.clone()), LoadImage.cible, Integer.valueOf(line[2]), 0, 1, 0, null));
                            initX+=sizeZone;
                            endX+=sizeZone;
                        }
                        break;
                    case 1: // straight movement
                        for (int i = 0; i<Integer.valueOf(line[0]); i++){ // target spawn
                            Coord tempCoord = new Coord(GameState.getRandomNumber(initX, endX), GameState.getRandomNumber(initY, endY));
                            tempLevel.addTargets(new Target(GameState.randomStraight(initX, endX, initY, endY), LoadImage.cible, Integer.valueOf(line[2]), AncestorEntity.straightDeplacement, 1, 0, null));
                            initX+=sizeZone;
                            endX+=sizeZone;
                        }
                        break;
                    case 2: // curved movement
                        for (int i = 0; i<Integer.valueOf(line[0]); i++){ // target spawn
                            Coord tempCoord = new Coord(GameState.getRandomNumber(initX, endX), GameState.getRandomNumber(initY, endY));
                            tempLevel.addTargets(new Target(GameState.randomStraight(initX, endX, initY, endY), LoadImage.cible, Integer.valueOf(line[2]), (int)Math.round(Math.random()+1), 1, 0, null));
                            initX+=sizeZone;
                            endX+=sizeZone;
                        }
                        break;
                    default:
                        for (int i = 0; i<Integer.valueOf(line[0]); i++){ // target spawn
                            Coord tempCoord = new Coord(GameState.getRandomNumber(initX, endX), GameState.getRandomNumber(initY, endY));
                            tempLevel.addTargets(new Target(new Straight(tempCoord.clone(), tempCoord.clone()), LoadImage.cible, Integer.valueOf(line[2]), 0, 1, 0, null));
                            initX+=sizeZone;
                            endX+=sizeZone;
                        }
                        break;
                }

                listLevel.add(tempLevel);
            }
        } catch (Exception e) {
            System.out.println("level file not found \n"+e.getMessage());
        }
    }


    public Level getActualLevel(){
        return listLevel.get(actualLevel);
    }

    public int getLevelNum(){
        return listLevel.get(actualLevel).getLevelNum();
    }

    public List<Target> getTargets(){
        return listLevel.get(actualLevel).getTargets();
    }

    public void removeTarget(Target c) {
        listLevel.get(actualLevel).removeTarget(c);;
    }

    public boolean levelCleared(){
        return listLevel.get(actualLevel).levelCleared();
    }

    public void addTargets(Target... c) {
        listLevel.get(actualLevel).addTargets(c);
    }

    public void nextLevel(){
        actualLevel++;
        actualLevel=actualLevel%listLevel.size();
    }

    public void clearTarget(){
        listLevel.get(actualLevel).clearTarget();
    }
}
