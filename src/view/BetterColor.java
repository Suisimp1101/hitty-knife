package src.view;

import java.awt.Color;

/**
 * A class allowing you to implement a "multicolor" color
 */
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

    /**
     * @return the new BetterColor for the multicolor color
     */
    public BetterColor update(){
        return new BetterColor(randomC, actualColor);
    }
    

}
