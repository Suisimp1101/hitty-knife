package src.view;

import java.awt.Color;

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
        return actualColor;
    }   
    

}
