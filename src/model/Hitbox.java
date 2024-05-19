package src.model;
import java.awt.Polygon;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import src.model.Entite.AncestorEntity;

/**
 * Class representing the visual edges of each object
 */
public class Hitbox {
    Polygon contenu = new Polygon();
    ArrayList<Coord> listPoint = new ArrayList<>();

    public Hitbox(AncestorEntity obj){
        BufferedImage img = obj.getImgChar().getSprite();
        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        for (int x = 0; x < img.getWidth(); x++) {
            for (int y = 0; y < img.getHeight(); y++) {
                int color = img.getRGB(x, y);
                int alpha = (color >> 24) & 0xFF;
                if (alpha != 0) {
                    // This sets the edges to the current coordinate
                    // if this pixel lies outside the current boundaries
                    minX = Math.min(x, minX);
                    maxX = Math.max(x, maxX);
                    minY = Math.min(y, minY);
                    maxY = Math.max(y, maxY);
                }
            }
        }
        listPoint.add(new Coord(obj.getVect().getOrigine().getX()+minX, obj.getVect().getOrigine().getY()+minY));
        listPoint.add(new Coord(obj.getVect().getOrigine().getX()+minX+maxX, obj.getVect().getOrigine().getY()+minY));
        listPoint.add(new Coord(obj.getVect().getOrigine().getX()+minX+maxX, obj.getVect().getOrigine().getY() + maxY));
        listPoint.add(new Coord(obj.getVect().getOrigine().getX()+minX, obj.getVect().getOrigine().getY() + maxY));
        for (Coord p : listPoint){
            contenu.addPoint(p.getX(), p.getY());
        }
    }

    public Polygon getContenu() {
        return contenu;
    }

    /**
     * moves the hitbox x on the abscissa and y on the ordinate taking into account the angle of the entity
     * @param x the translation in abscissa to be done
     * @param y the translation in ordinate to be done
     * @param angle the angle of the entity
     */
    public void translate(int x, int y, int angle){
        for (Coord c:listPoint){
            c.setX(c.getX()+x);
            c.setY(c.getY()+y);
        }
        contenu.translate(x, y);
        rotate(angle);
    }

    /**
     * rotates the hitbox with the degree of angle
     * @param angle the degree to rotate
     */
    public void rotate(int angle){
        double angleRadians = Math.toRadians(angle);
        double centerX = 0, centerY = 0;
        for (Coord c : listPoint){
            centerX += c.getX();
            centerY += c.getY();
        }
        centerX /= listPoint.size(); centerY /= listPoint.size();
        ArrayList<Coord> listPointRotated = new ArrayList<>();
        
        for (Coord c : listPoint){
            double translatedX = c.getX() - centerX;
            double translatedY = c.getY() - centerY;
            double rotatedX = translatedX * Math.cos(angleRadians) - translatedY * Math.sin(angleRadians);
            double rotatedY = translatedX * Math.sin(angleRadians) + translatedY * Math.cos(angleRadians);
            rotatedX += centerX;
            rotatedY += centerY;
            listPointRotated.add(new Coord((int)Math.round(rotatedX), (int)Math.round(rotatedY)));
        }

        this.contenu.reset();
        for (Coord c:listPointRotated){
            this.contenu.addPoint(c.getX(), c.getY());
        }
    }
}
