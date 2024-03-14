package src.view;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

public class LoadImage {
    private final BufferedImage sprite;

    public LoadImage(String path, int width, int height) {
        BufferedImage temp;
        try {
            temp=ImageIO.read(new File(path));
        } catch (Exception e) {
            if(path.equals("src/ressources/erreur.png")){
                System.exit(0);
            }
            System.out.println(e.getMessage());
            System.out.println("erreur, le chemin "+path+" est invalide, impossible de charger l'image, elle sera remplacer par une image erreur");
            temp = erreur.getSprite();
        }
        temp = resize(temp, width, height);
        sprite=temp;
    }

    public BufferedImage getSprite(){
        return sprite;
    }

    public static BufferedImage rotate(BufferedImage img, int degre){
        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(degre),img.getWidth()/2, img.getHeight()/2 );
        AffineTransformOp op = new AffineTransformOp(transform, AffineTransformOp.TYPE_BILINEAR);
        img = op.filter(img, null);
        return img;
    }

    public static BufferedImage resize(BufferedImage img, int width, int height){
        if (img == null){
            try {img= ImageIO.read(new File("src/ressources/erreur.png"));} catch (Exception e) {System.out.println(e.getMessage());}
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
    
    public static LoadImage erreur = new LoadImage("src/ressources/erreur.png", 300, 300);
    public static LoadImage couteau = new LoadImage("src/ressources/DefaultKnife.png", 128, 128);
    public static LoadImage redKnife = new LoadImage("src/ressources/RedKnife.png", 128,128);
    public static LoadImage blueKnife = new LoadImage("src/ressources/BlueKnife.png", 128,128);
    public static LoadImage lifeKnife = new LoadImage("src/ressources/LifeKnife.png", -1, -1);
    public static LoadImage cible = new LoadImage("src/ressources/Target.png", 125, 125);
    public static LoadImage blueTarget = new LoadImage("src/ressources/BlueTarget.png", 125, 125);
    public static LoadImage goldenTarget = new LoadImage("src/ressources/GoldenTarget.png", 125, 125);
    public static LoadImage background1 = new LoadImage("src/ressources/background1.png", 1920, 1080);
    public static LoadImage menuPrincipal = new LoadImage("src/ressources/menu_principal.png", 1920, 1080);
    public static LoadImage soloButton = new LoadImage("src/ressources/Buttons/SoloButton.png", 350, 250);
    public static LoadImage coopButton = new LoadImage("src/ressources/Buttons/CoopButton.png", 350, 250);
    public static LoadImage versusButton = new LoadImage("src/ressources/Buttons/VSButton.png", 350, 250);
    public static LoadImage imgBOSS1 = new LoadImage("src/ressources/boss1.png", 200, 200);
    public static LoadImage imgHeart = new LoadImage("src/ressources/coeur.png", -1, -1);
    public static LoadImage endMenu = new LoadImage("src/ressources/endscreen.jpg", 1920, 1080);
    public static LoadImage resumeButton = new LoadImage("src/ressources/Buttons/Resume.png", 188, 46);
    public static LoadImage selectedResumeButton = new LoadImage("src/ressources/Buttons/selectedResume.png", 216, 46);
    public static LoadImage menuButton = new LoadImage("src/ressources/Buttons/Menu.png", 120, 46);
    public static LoadImage selectedMenuButton = new LoadImage("src/ressources/Buttons/selectedMenu.png", 148, 46);
    public static LoadImage exitButton = new LoadImage("src/ressources/Buttons/Exit.png", 120, 46);
    public static LoadImage selectedExitButton = new LoadImage("src/ressources/Buttons/selectedExit.png", 148, 46);
}
