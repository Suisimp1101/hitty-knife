package src.view;

import java.awt.Color;

public class BetterColor {
    private Color actualColor;
    private boolean randomC;

    public BetterColor(boolean randomColor, Color c){
        randomC=randomColor;
        if (randomColor){
            actualColor = new Color((int)(Math.random()*254), (int)(Math.random()*254), (int)(Math.random()*254), 150);
        } else {
            actualColor = c;
        }

    }

    public Color getActualColor(){
        return actualColor;
    }

    public BetterColor update(){
        return new BetterColor(randomC, actualColor);
    }
    

}
