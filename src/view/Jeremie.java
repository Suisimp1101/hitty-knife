package src.view;

import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;

import src.model.Coord;
import src.model.Couteau;
import src.model.Vecteur;

public class Jeremie extends JPanel{
    Couteau c; // mit içi arbitrairement, à enlever

    public Jeremie(){
        this.setPreferredSize(new Dimension(300, 300));
        c = new Couteau(new Vecteur(0, 0, false, new Coord(0,0)), ChargeImage.couteau, 1);
    }

    @Override
    public void paintComponent(Graphics g){
        for (Couteau c:Couteau.couteauActif){
            g.drawImage(c.getImgChar().getSprite(), c.getVect().getPos().getX(), c.getVect().getPos().getY(), null);
            System.out.println("effectué");
        }
    }
}
