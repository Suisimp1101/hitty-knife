package src.view;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

public class ChargeImage {
    private final BufferedImage sprite;

    public ChargeImage(String path, int width, int height) {
        BufferedImage temp;
        try {
            temp=ImageIO.read(new File(path));
        } catch (Exception e) {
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
            try {img= ImageIO.read(new File("src/asset/imageTest.png"));} catch (Exception e) {return null;}
        }
        Image tmp = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        BufferedImage dimg = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = dimg.createGraphics();
        g2d.drawImage(tmp, 0, 0, null);
        g2d.dispose();

        return dimg;

    }
    

    public static ChargeImage erreur = new ChargeImage("src/ressources/erreur.png", 300, 300);
    public static ChargeImage couteau = new ChargeImage("src/ressources/couteau2.png", 100, 100);
    public static ChargeImage cible = new ChargeImage("src/ressources/TargetPlaceHolder.png", 100, 100);
}
