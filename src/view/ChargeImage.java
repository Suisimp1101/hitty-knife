package src.view;

import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

public class ChargeImage {
    private final BufferedImage sprite;

    public ChargeImage(String path) {
        BufferedImage temp;
        try {
            temp=ImageIO.read(new File(path));
        } catch (Exception e) {
            System.out.println("erreur, le chemin "+path+" est invalide, impossible de charger l'image, elle sera remplacer par une image erreur");
            temp = erreur.getSprite();
        }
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
    
    public static ChargeImage erreur = new ChargeImage("src/ressources/erreur.png");
    public static ChargeImage couteau = new ChargeImage("src/ressources/couteau2.png");
    public static ChargeImage cible = new ChargeImage("src/ressources/TargetPlaceHolder.png");
}
