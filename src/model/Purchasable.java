package src.model;

import src.view.Board;
import src.view.LoadImage;
import src.view.Window;

public enum Purchasable {
    TRIGOPARTICLE(0, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/FollowButton.png", (int)(Board.tailleEcran.getWidth()/5.49), (int)(Board.tailleEcran.getHeight()/4.32)), "Trigonometric particle"),
    ROUNDPARTICLE(5000, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/VSButton.png", (int)(Board.tailleEcran.getWidth()/5.49), (int)(Board.tailleEcran.getHeight()/4.32)), "Round particle"),
    RANDOMPARTICLE(10000, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/CoopButton.png", (int)(Board.tailleEcran.getWidth()/5.49), (int)(Board.tailleEcran.getHeight()/4.32)), "Random particle"),
    RANDOMCOLOR(4000, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/SoloButton.png", (int)(Board.tailleEcran.getWidth()/5.49), (int)(Board.tailleEcran.getHeight()/4.32)), "Random color"),
    REDCOLOR(0, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/GoldenTarget.png", (int)(Board.tailleEcran.getWidth()/15.36), (int)(Board.tailleEcran.getHeight()/8.64)), "Red color"),
    BLUECOLOR(1000, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/BlueTarget.png", (int)(Board.tailleEcran.getWidth()/15.36), (int)(Board.tailleEcran.getHeight()/8.64)), "Blue color"),
    GREENCOLOR(1000, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/Target.png", (int)(Board.tailleEcran.getWidth()/15.36), (int)(Board.tailleEcran.getHeight()/8.64)), "Green color"),
    SPEEDYKNIFE(1500, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/BlueKnife.png", (int)(Board.tailleEcran.getWidth()/15),(int)(Board.tailleEcran.getHeight()/8.44)), "SpeedyKnife"),
    DEFAULTKNIFE(0, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/RedKnife.png", (int)(Board.tailleEcran.getWidth()/15),(int)(Board.tailleEcran.getHeight()/8.44)), "Default knife");

    private int price;
    private LoadImage purchasableImage;
    private String name;

    private Purchasable(int price, LoadImage purchasableImage, String name){
        this.price = price;
        this.purchasableImage=purchasableImage;
        this.name=name;
    }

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
