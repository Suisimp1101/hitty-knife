package src.view;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class LoadImage {
    private BufferedImage sprite;
    private static final double width = Board.tailleEcran.getWidth();
    private static final double height = Board.tailleEcran.getHeight();

    public LoadImage(String path, int width, int height) {
        BufferedImage temp;
        try {
            temp=ImageIO.read(new File(path));
        } catch (Exception e) {
            if(path.equals(Window.BASE+Window.TEXTUREPACK+"Image/erreur.png")){
                System.exit(0);
            }
            System.out.println(e.getMessage());
            System.out.println("erreur, le chemin "+path+" est invalide, impossible de charger l'image, elle sera remplacée par une image erreur");
            temp = erreur.getSprite();
        }
        temp = resize(temp, width, height);
        sprite=temp;
    }


    //Renvoie une image d'un autre dossier
    public BufferedImage LoadNewImage(String newPath){
        try {
            return ImageIO.read(new File(newPath));
        } catch (IOException e) {
            System.out.println(e.getMessage());
            System.out.println("erreur, le chemin "+newPath+" est invalide, impossible de charger l'image, elle sera remplacée par une image erreur");
            return (erreur.getSprite());
        }        
    }

    //Charge la nouvelle image
    public void reloadImage(String newPath, int width, int height) {
        BufferedImage newSprite = LoadNewImage(newPath);
        if (newSprite != null) {
            this.sprite = resize(newSprite, width, height);
        } else {
            System.out.println("erreur, le chemin "+newPath+" est invalide, impossible de charger l'image, elle sera remplacée par une image erreur");
        }
    }

    public BufferedImage getSprite(){
        return sprite;
    }

    public static BufferedImage rotate(BufferedImage img, int degre){
        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(degre), img.getWidth()/2, img.getHeight()/2);
        AffineTransformOp op = new AffineTransformOp(transform, AffineTransformOp.TYPE_BILINEAR);
        img = op.filter(img, null);
        return img;
    }

    public static BufferedImage resize(BufferedImage img, int width, int height){
        if (img == null){
            try {img= ImageIO.read(new File(Window.BASE+Window.TEXTUREPACK+"Image/erreur.png"));} catch (Exception e) {System.out.println(e.getMessage());}
        }
        if (width == -1){width = img.getWidth();} 
        if (height == -1){height = img.getHeight();}

        Image tmp = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        BufferedImage dimg = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = dimg.createGraphics();
        g2d.drawImage(tmp, 0, 0, null);
        g2d.dispose();

        return dimg;
    }


    public static LoadImage erreur = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/erreur.png", (int)(width/6.4), (int)(height/3.6));
    public static LoadImage couteau = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/BlueKnife.png", (int)(width/15), (int)(height/8.44));
    public static LoadImage redKnife = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/RedKnife.png", (int)(width/15),(int)(height/8.44));
    public static LoadImage blueKnife = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/BlueKnife.png", (int)(width/15),(int)(height/8.44));
    public static LoadImage lifeKnife = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/LifeKnife.png", -1, -1);
    public static LoadImage cible = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/Target.png", (int)(width/15.36), (int)(height/8.64));
    public static LoadImage blueTarget = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/BlueTarget.png", (int)(width/15.36), (int)(height/8.64));
    public static LoadImage goldenTarget = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/GoldenTarget.png", (int)(width/15.36), (int)(height/8.64));
    public static LoadImage background1 = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/background2.png", (int)(width), (int)(height));
    public static LoadImage menuPrincipal = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/menu_principal.png", (int)(width), (int)(height));
    public static LoadImage soloButton = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/SoloButton.png", (int)(width/5.49), (int)(height/4.32));
    public static LoadImage coopButton = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/CoopButton.png", (int)(width/5.49), (int)(height/4.32));
    public static LoadImage versusButton = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/VSButton.png", (int)(width/5.49), (int)(height/4.32));
    public static LoadImage followButton = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/FollowButton.png", (int)(width/5.49), (int)(height/4.32));
    public static LoadImage imgBOSS1 = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/boss1.png", (int)(width/9.6),  (int)(height/5.4));
    public static LoadImage imgHeart = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/coeur.png", -1, -1);
    //public static LoadImage endMenu = new LoadImage(Window.BASE+Window.TEXTUREPACK+"endscreen.jpg", (int)(width),  (int)(height));
    public static LoadImage resumeButton = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/Resume.png", (int)(width/10.21), (int)(height/23.48));
    public static LoadImage selectedResumeButton = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/selectedResume.png", (int)(width/8.9), (int)(height/23.48));
    public static LoadImage menuButton = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/Menu.png", (int)(width/16), (int)(height/23.48));
    public static LoadImage selectedMenuButton = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/selectedMenu.png", (int)(width/12.97), (int)(height/23.48));
    public static LoadImage exitButton = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png", (int)(width/16), (int)(height/23.48));
    public static LoadImage selectedExitButton = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Buttons/selectedExit.png", (int)(width/12.97), (int)(height/23.48));
    public static LoadImage endMenuSolo = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/endscreenSolo.jpg", (int)(width),  (int)(height));               //image de fond de l'écran de fin du mode Solo
    public static LoadImage endMenuCoop = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/endscreenCoop.png", (int)(width),  (int)(height));               //image de fond de l'écran de fin du mode Coop
    public static LoadImage endMenuVs = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/endscreenVS.png", (int)(width),  (int)(height));                   //image de fond de l'écran de fin du mode Versus
    public static LoadImage endMenuFollow = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/endscreenFollow.png", (int)(width),  (int)(height));           //image de fond de l'écran de fin du mode Follow
    public static LoadImage menuSelection = new LoadImage(Window.BASE+Window.TEXTUREPACK+"Image/MenuSelection.png", (int)(width), (int)(height));
}
