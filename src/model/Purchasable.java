package src.model;

import src.view.LoadImage;

public enum Purchasable {
    TRIGOPARTICLE(100, null, "rectangular particle"), 
    ROUNDPARTICLE(100, null, "round particle"), 
    RANDOMPARTICLE(100, null, "random particle"), 
    RANDOMCOLOR(100, null, "random color"), 
    REDCOLOR(100, null, "red color"), 
    BLUECOLOR(100, null, "blue color"), 
    GREENCOLOR(100, null, "green color"),
    SPEEDYKNIFE(100, null, "speedyKnife"),
    DEFAULTKNIFE(0, null, "default knife");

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
