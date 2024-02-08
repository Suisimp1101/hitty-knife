package src.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import javax.swing.Timer;

import src.model.Coord;
import src.model.Vecteur;
import src.model.Entite.Couteau;

public class Jeremie extends JPanel{
    Couteau c; // mit içi arbitrairement, à enlever
    static Dimension tailleEcran = java.awt.Toolkit.getDefaultToolkit().getScreenSize();

    public Jeremie(){
        c = new Couteau(new Vecteur(new Coord(20, 20), new Coord(20, 20)), ChargeImage.couteau, 0, 0);
        this.update();
    }

    public void update(){
        new Timer(10, (a) -> {repaint();}).start();
    }

    @Override
    public void paintComponent(Graphics g){
        g.setColor(Color.WHITE);
        ((Graphics2D)g).fill(getBounds());
        g.setColor(Color.BLACK);
        g.drawImage(c.getImgChar().getSprite(), c.getHitbox().getActuelPos().getX(), c.getHitbox().getActuelPos().getY(), null);
        ((Graphics2D)g).draw(c.getHitbox().getContenu());
    }
}
