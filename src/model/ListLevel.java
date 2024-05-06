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
    public static ArrayList<Integer> testInitX = new ArrayList<>();
    public static ArrayList<Integer> testEndX = new ArrayList<>();

    public ListLevel(){
        actualLevel = 0;
    
        try{
            Scanner scan = new Scanner(new FileInputStream(levelFilePath));
            scan.nextLine(); // do not delete, it allows you to ignore the first line of explanation of the Level file
            int indice = 0;
            String[] line; // list containing information on the number of targets(pos 0), their movement type (pos 1) and movement speed (pos 2)
            testInitX.clear();
            testEndX.clear();

            while(scan.hasNextLine()){
                line = scan.nextLine().split("_");
                Level tempLevel = new Level(listLevel.size()+1, (line[0].equals("0")), Integer.valueOf(line[1]), Integer.valueOf(line[2]));

                int sizeZone= (int)Board.tailleEcran.getWidth()/Math.max(Integer.valueOf(line[0]),1);
                int initX = (int)((Board.tailleEcran.getWidth()/15.36)/2);
                int initY= (int)(Board.tailleEcran.getHeight()/8.64);
                int endX= sizeZone;
                int endY=(int)Board.tailleEcran.getHeight()/2;

                if (line[0].equals("0")){
                    tempLevel.addBoss();
                } else {
                    for (int i=0; i<Integer.valueOf(line[0]); i++){
                        if (indice == 0){
                            testInitX.add(initX);
                            testEndX.add(endX);
                        }
                        tempLevel.addRandomTargets(initX, endX, initY, endY);
                        initX+=sizeZone;
                        endX+=sizeZone-(int)((Board.tailleEcran.getWidth()/15.36)/2);
                    }
                }

                listLevel.add(tempLevel);
                indice++;
            }
        } catch (Exception e) {
            System.out.println("error with level file : "+e.getMessage());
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

    public void nextLevel(){
        actualLevel++;
        actualLevel=actualLevel%listLevel.size();
        listLevel.get(actualLevel).reRandom();
    }

    public void clearTarget(){
        listLevel.get(actualLevel).clearTarget();
    }
}
