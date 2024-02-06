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

    public static BufferedImage rotate(BufferedImage img, int degree){
        /* détermine la valeur en radian de l'angle*/
		double angle_radian = -degree * Math.PI / 180.0;
 
		/*pour éviter pleins d'appel, on stocke les valeurs*/
		double tcos = Math.cos(angle_radian);
		double tsin = Math.sin(angle_radian);
 
		/*calcul de la taille de l'image de destination*/
		int largeurdest= (int)  Math.ceil(img.getWidth() * Math.abs(tcos) + img.getHeight()* Math.abs(tsin));
		int hauteurdest= (int)  Math.ceil(img.getWidth()* Math.abs(tsin) + img.getHeight() * Math.abs(tcos));

		/*on redimensionne l'image*/
		BufferedImage out = new BufferedImage(largeurdest, hauteurdest, BufferedImage.TYPE_INT_RGB);
 
		/*calcul du centre des images*/
		int mxdest = out.getWidth()/2;
		int mydest = out.getHeight()/2;
		int mx = img.getWidth()/2;
		int my = img.getHeight()/2;
 		for(int j=0;j< out.getHeight();j++) {
			for(int i=0;i< out.getWidth();i++) {
			    /* on détermine la valeur de pixel qui correspond le mieux pour la position
			    * i,j de la surface de destination */
                /* on détermine la meilleure position sur la surface d'origine en appliquant
			    * une matrice de rotation inverse
			    */
 
			    int bx = (int) (Math.ceil(tcos * (i-mxdest) + tsin * (j-mydest) + mx));
			    int by = (int) (Math.ceil (-tsin * (i-mxdest) + tcos * (j-mydest) + my));
			    /* on vérifie que l'on ne sort pas des bords*/
			    if (bx>=0 && bx< img.getWidth() && by>=0 && by< img.getHeight()) {
                    out.setRGB(i, j, img.getRGB(bx, by));
                }
            }
        }
        return out;
    }

    static ChargeImage erreur = new ChargeImage("src/ressources/erreur.png");
    static ChargeImage couteau = new ChargeImage("src/ressources/couteau.png");
}
