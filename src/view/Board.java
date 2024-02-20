package src.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;
import javax.swing.Timer;

import src.controller.ControllerCouteau;
import src.model.GameState;
import src.model.Entite.Couteau;
import src.model.Entite.Cible;

public class Board extends JPanel{
    GameState game;
    public static Dimension tailleEcran = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
    ControllerCouteau controller;

    public Board(){
        game = new GameState();
        this.update();
        controller = new ControllerCouteau(game);
        this.addKeyListener(controller);
        this.setFocusable(true); // Ensure the board is focusable
        this.requestFocusInWindow(); // Request focus for the board to receive key events
    }

    public void update(){
        new Timer(10, (a) -> {
            repaint();
            game.update();
        }).start();
    }

    @Override
    public void paintComponent(Graphics g){
        g.setColor(Color.WHITE);
        ((Graphics2D)g).fill(getBounds());
        drawTargets(g);
        drawCut(g);
    }


    /*
     * fonction s'occupant de draw le couteau 
     */
    public void drawCut(Graphics g){
        for(Couteau c : game.getCouteauActif()) {
            g.setColor(Color.BLACK);
            //((Graphics2D)g).draw(c.getHitbox().getContenu());
            g.drawImage(ChargeImage.rotate(c.getImgChar().getSprite(), c.getActuelRotation()), c.getActualPos().getX(), c.getActualPos().getY(), null);
            g.setColor(Color.RED);
            //((Graphics2D)g).drawLine(c.getVect().getOrigine().getX(), c.getVect().getOrigine().getY(), c.getVect().getArrive().getX(), c.getVect().getArrive().getY());
            //((Graphics2D)g).fillOval(c.getVect().getArrive().getX(), c.getVect().getArrive().getY(), 10, 10);
        }
    }

    public void drawTargets(Graphics g) {
        for(Cible c : game.getCiblesActives()) {
            //((Graphics2D)g).draw(c.getHitbox().getContenu());

            g.drawImage(c.getImgChar().getSprite(), c.getActualPos().getX(), c.getActualPos().getY(), null);
            
            g.setColor(Color.RED);
            //((Graphics2D)g).drawLine(c.getVect().getOrigine().getX(), c.getVect().getOrigine().getY(), c.getVect().getArrive().getX(), c.getVect().getArrive().getY());
            //((Graphics2D)g).fillOval(c.getVect().getArrive().getX(), c.getVect().getArrive().getY(), 10, 10);
        }
    }

}
