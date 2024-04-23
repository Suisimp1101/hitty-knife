package src.view;

import java.awt.Color;
import java.util.ArrayList;

public class BetterColor {
    private Color actualColor;


    public BetterColor(boolean randomColor, Color c){
        if (randomColor){
            actualColor = new Color((int)(Math.random()*254), (int)(Math.random()*254), (int)(Math.random()*254), 150);
        } else {
            actualColor = c;
        }

    }

    public Color getActualColor(){
        System.out.println(actualColor.getGreen() + ", " + actualColor.getGreen() + ", " + actualColor.getRed());
        return actualColor;
    }   
    

}
