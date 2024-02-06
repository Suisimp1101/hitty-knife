package src.view;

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

    public Jeremie(){
        this.setPreferredSize(new Dimension(300, 300));
        c = new Couteau(new Vecteur(0, 0, false, new Coord(0,0)), ChargeImage.couteau, 1);
        this.update();
    }

    public void update(){
        System.out.println("update lancé");
        new Timer(10, (a) -> {repaint();System.out.println("a");}).start();
    }

    @Override
    public void paintComponent(Graphics g){
        for (Couteau c:Couteau.couteauActif){
            BufferedImage img = c.getImgChar().getSprite();
            img = ChargeImage.rotate(img, c.getActuelRotation());
            g.drawImage(img, c.getVect().getPos().getX(), c.getVect().getPos().getY(), null);
            c.addRotation();
            System.out.println(c.getActuelRotation());
        }
    }
}
