package src.model;

import src.view.Board;
import src.view.LoadImage;
import src.view.Window;

/**
 * Enum of every item purchasable
 */
public enum Purchasable {
    //Every purchasable item with its price , sprite and name
    TRIGOPARTICLE(0, new LoadImage("Image/trigo.png", (int)(Board.tailleEcran.getWidth()/10.98), (int)(Board.tailleEcran.getHeight()/8.64)), "Trigonometric particle"),
    ROUNDPARTICLE(5000, new LoadImage("Image/round.png", (int)(Board.tailleEcran.getWidth()/10.98), (int)(Board.tailleEcran.getHeight()/8.64)), "Round particle"),
    RANDOMPARTICLE(10000, new LoadImage("Image/random.png", (int)(Board.tailleEcran.getWidth()/10.98), (int)(Board.tailleEcran.getHeight()/8.64)), "Random particle"),
    RANDOMCOLOR(4000, new LoadImage("Image/randomColor.png", (int)(Board.tailleEcran.getWidth()/15.36), (int)(Board.tailleEcran.getHeight()/8.64)), "Random color"),
    REDCOLOR(0, new LoadImage("Image/red.png", (int)(Board.tailleEcran.getWidth()/15.36), (int)(Board.tailleEcran.getHeight()/8.64)), "Red color"),
    BLUECOLOR(1000, new LoadImage("Image/blue.png", (int)(Board.tailleEcran.getWidth()/15.36), (int)(Board.tailleEcran.getHeight()/8.64)), "Blue color"),
    GREENCOLOR(1000, new LoadImage("Image/green.png", (int)(Board.tailleEcran.getWidth()/15.36), (int)(Board.tailleEcran.getHeight()/8.64)), "Green color"),
    SPEEDYKNIFE(1500, new LoadImage("Image/BlueKnife.png", (int)(Board.tailleEcran.getWidth()/15),(int)(Board.tailleEcran.getHeight()/8.44)), "SpeedyKnife"),
    DEFAULTKNIFE(0, LoadImage.couteau, "Default knife");

    private int price; //Item's price
    private LoadImage purchasableImage; //Item's sprite
    private String name; //Item's name

    private Purchasable(int price, LoadImage purchasableImage, String name){
        this.price = price;
        this.purchasableImage=purchasableImage;
        this.name=name;
    }

    //Getters and setters
    public int getPrice(){
        return price;
    }    
    public LoadImage getPurchasableImage(){
        return purchasableImage;
    }
    public String getName(){
        return name;
    }
}
