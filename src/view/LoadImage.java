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
            if(path.equals(Window.BASE+"erreur.png")){
                System.exit(0);
            }
            System.out.println(e.getMessage());
            System.out.println("erreur, le chemin "+path+" est invalide, impossible de charger l'image, elle sera remplacée par une image erreur");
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
            try {img= ImageIO.read(new File(Window.BASE+"erreur.png"));} catch (Exception e) {System.out.println(e.getMessage());}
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
    
    public static LoadImage erreur = new LoadImage(Window.BASE+"erreur.png", 300, 300);
    public static LoadImage couteau = new LoadImage(Window.BASE+"DefaultKnife.png", 128, 128);
    public static LoadImage redKnife = new LoadImage(Window.BASE+"RedKnife.png", 128,128);
    public static LoadImage blueKnife = new LoadImage(Window.BASE+"BlueKnife.png", 128,128);
    public static LoadImage lifeKnife = new LoadImage(Window.BASE+"LifeKnife.png", -1, -1);
    public static LoadImage cible = new LoadImage(Window.BASE+"Target.png", 125, 125);
    public static LoadImage blueTarget = new LoadImage(Window.BASE+"BlueTarget.png", 125, 125);
    public static LoadImage goldenTarget = new LoadImage(Window.BASE+"GoldenTarget.png", 125, 125);
    public static LoadImage background1 = new LoadImage(Window.BASE+"background1.png", 1920, 1080);
    public static LoadImage menuPrincipal = new LoadImage(Window.BASE+"menu_principal.png", 1920, 1080);
    public static LoadImage soloButton = new LoadImage(Window.BASE+"Buttons/SoloButton.png", 350, 250);
    public static LoadImage coopButton = new LoadImage(Window.BASE+"Buttons/CoopButton.png", 350, 250);
    public static LoadImage versusButton = new LoadImage(Window.BASE+"Buttons/VSButton.png", 350, 250);
    public static LoadImage imgBOSS1 = new LoadImage(Window.BASE+"boss1.png", 200, 200);
    public static LoadImage imgHeart = new LoadImage(Window.BASE+"coeur.png", -1, -1);
    public static LoadImage resumeButton = new LoadImage(Window.BASE+"Buttons/Resume.png", 188, 46);
    public static LoadImage selectedResumeButton = new LoadImage(Window.BASE+"Buttons/selectedResume.png", 216, 46);
    public static LoadImage menuButton = new LoadImage(Window.BASE+"Buttons/Menu.png", 120, 46);
    public static LoadImage selectedMenuButton = new LoadImage(Window.BASE+"Buttons/selectedMenu.png", 148, 46);
    public static LoadImage exitButton = new LoadImage(Window.BASE+"Buttons/Exit.png", 120, 46);
    public static LoadImage selectedExitButton = new LoadImage(Window.BASE+"Buttons/selectedExit.png", 148, 46);
    public static LoadImage endMenuSolo = new LoadImage(Window.BASE+"endscreenSolo.jpg", 1920, 1080);               //image de fond de l'écran de fin du mode Solo
    public static LoadImage endMenuCoop = new LoadImage(Window.BASE+"endscreenCoop.png", 1920, 1080);               //image de fond de l'écran de fin du mode Coop
    public static LoadImage endMenuVs = new LoadImage(Window.BASE+"endscreenVS.png", 1920, 1080);                   //image de fond de l'écran de fin du mode Versus
    public static LoadImage endMenuFollow = new LoadImage(Window.BASE+"endscreenFollow.png", 1920, 1080);           //image de fond de l'écran de fin du mode Follow
}   
