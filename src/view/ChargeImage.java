package src.view;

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


    /*
     * a faire, transforme l'image pour la tourner
     */
    public void rotation(int rota){

    }

    static ChargeImage erreur = new ChargeImage("src/ressources/erreur.png");
    static ChargeImage couteau = new ChargeImage("src/ressources/couteau.png");
}
