package src.model;

import src.view.Board;
import src.view.LoadImage;
import src.view.Window;

public enum Purchasable {
    TRIGOPARTICLE(100, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png", (int)(Board.tailleEcran.getWidth()/16), (int)(Board.tailleEcran.getHeight()/23.48)), "rectangular particle"),
    ROUNDPARTICLE(100, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png", (int)(Board.tailleEcran.getWidth()/16), (int)(Board.tailleEcran.getHeight()/23.48)), "round particle"),
    RANDOMPARTICLE(100, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png", (int)(Board.tailleEcran.getWidth()/16), (int)(Board.tailleEcran.getHeight()/23.48)), "random particle"),
    RANDOMCOLOR(100, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png", (int)(Board.tailleEcran.getWidth()/16), (int)(Board.tailleEcran.getHeight()/23.48)), "random color"),
    REDCOLOR(100, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png", (int)(Board.tailleEcran.getWidth()/16), (int)(Board.tailleEcran.getHeight()/23.48)), "red color"),
    BLUECOLOR(100, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png", (int)(Board.tailleEcran.getWidth()/16), (int)(Board.tailleEcran.getHeight()/23.48)), "blue color"),
    GREENCOLOR(100, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png", (int)(Board.tailleEcran.getWidth()/16), (int)(Board.tailleEcran.getHeight()/23.48)), "green color"),
    SPEEDYKNIFE(100, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png", (int)(Board.tailleEcran.getWidth()/16), (int)(Board.tailleEcran.getHeight()/23.48)), "speedyKnife"),
    DEFAULTKNIFE(0, new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png", (int)(Board.tailleEcran.getWidth()/16), (int)(Board.tailleEcran.getHeight()/23.48)), "default knife");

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
