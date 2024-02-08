package src.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;
import javax.swing.Timer;

import src.model.Coord;
import src.model.Couteau;
import src.model.Vecteur;

public class Jeremie extends JPanel{
    Couteau c; // mit içi arbitrairement, à enlever
    static Dimension tailleEcran = java.awt.Toolkit.getDefaultToolkit().getScreenSize();

    public Jeremie(){
        System.out.println(tailleEcran);
        c = new Couteau(new Vecteur(0, 0, false, new Coord((int)tailleEcran.getWidth()/2-(ChargeImage.couteau.getSprite().getWidth()/2),(int)tailleEcran.getHeight()-ChargeImage.couteau.getSprite().getHeight())), ChargeImage.couteau, 1);
        this.update();
    }

    public void update(){
        new Timer(10, (a) -> {repaint();}).start();
    }

    @Override
    public void paintComponent(Graphics g){
        g.setColor(Color.WHITE);
        ((Graphics2D)g).fill(getBounds());
        for (Couteau c:Couteau.couteauActif){
            BufferedImage img = ChargeImage.rotate(c.getImgChar().getSprite(), c.getActuelRotation()); 
            g.drawImage(img, c.getVect().getPos().getX(), c.getVect().getPos().getY(), null);
            c.addRotation();
        }
    }
}
