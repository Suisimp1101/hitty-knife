package src.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

import src.model.Coord;
import src.model.Vecteur;
import src.model.Entite.Couteau;

public class Jeremie extends JPanel{
    Couteau c; // mit içi arbitrairement, à enlever
    static Dimension tailleEcran = java.awt.Toolkit.getDefaultToolkit().getScreenSize();

    public Jeremie(){
        c = new Couteau(new Vecteur(new Coord(10, 10), new Coord(500, 700)), ChargeImage.couteau, 5, 2);
        this.update();
    }

    public void update(){
        new Timer(10, (a) -> {repaint();c.addRotation();c.getHitbox().deplacementEnVecteur();}).start();
    }

    @Override
    public void paintComponent(Graphics g){
        g.setColor(Color.WHITE);
        ((Graphics2D)g).fill(getBounds());
        g.setColor(Color.BLACK);
        ((Graphics2D)g).draw(c.getHitbox().getContenu());
        drawCut(g, c);
        g.setColor(Color.RED);
        ((Graphics2D)g).drawLine(c.getVect().getOrigine().getX(), c.getVect().getOrigine().getY(), c.getVect().getArrive().getX(), c.getVect().getArrive().getY());
        ((Graphics2D)g).fillOval(c.getVect().getArrive().getX(), c.getVect().getArrive().getY(), 10, 10);
    }


    /*
     * fonction s'occupant de draw le couteau 
     */
    public void drawCut(Graphics g, Couteau c){
        g.drawImage(ChargeImage.rotate(c.getImgChar().getSprite(), c.getActuelRotation()), c.getHitbox().getActuelPos().getX(), c.getHitbox().getActuelPos().getY(), null);
    }

}
