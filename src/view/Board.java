package src.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyListener;

import javax.swing.JPanel;
import javax.swing.Timer;

import src.controller.SoloController;
import src.controller.TwoPlayerController;
import src.model.GameState;
import src.model.GameMode;
import src.model.Entite.Knife;
import src.model.Entite.Target;
import src.model.Entite.Unit;

public class Board extends JPanel{
    GameState game;
    public static Dimension tailleEcran = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
    KeyListener controller;

    public Board(GameMode mode){
        switch(mode) {
            case SOLO :
                game = new GameState(mode);
                this.update();
                controller = new SoloController(game);
                this.addKeyListener(controller);
                this.setFocusable(true); // Ensure the board is focusable
                this.requestFocusInWindow(); // Request focus for the board to receive key events
                break;

            case COOP :
                //Pas encore implémenter
                /*
                 * Idées d'implémentations (seulement pour le Board) :
                 * Doit contenir un nouveau controller, pouvant controler 2 couteaux
                 */
                break;

            case VERSUS :
                //Pas encore implémenter
                /*
                 * Idées d'implémentations (seulement pour le Board) :
                 * Doit contenir un nouveau controller, pouvant controler 2 couteaux
                 */
                game = new GameState(mode);
                this.update();
                controller = new TwoPlayerController(game);
                this.addKeyListener(controller);
                this.setFocusable(true); // Ensure the board is focusable
                this.requestFocusInWindow(); // Request focus for the board to receive key events
                break;

            case FOLLOWMODE :
                //Pas encore implémenter
                /*
                 * Idées d'implémentations (seulement pour le Board) :
                 */
                break;
        }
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
        g.drawImage(LoadImage.background1.getSprite(), 0, 0, null);
        drawTargets(g);
        drawCut(g);

        g.drawOval(Unit.point.getX()-10, Unit.point.getY()-10, 20, 20); //debug Bezier
        g.drawOval(Knife.point.getX()-10, Knife.point.getY()-10, 20, 20); //debug Bezier Knife
    }


    /*
     * fonction s'occupant de draw le couteau 
     */
    public void drawCut(Graphics g){
        for(Knife c : game.getCouteauActif()) {
            g.setColor(Color.BLACK);
            ((Graphics2D)g).draw(c.getHitbox().getContenu());
            g.drawImage(LoadImage.rotate(c.getImgChar().getSprite(), c.getActualRotation()), c.getActualPos().getX(), c.getActualPos().getY(), null);
            g.setColor(Color.RED);
            ((Graphics2D)g).drawLine(c.getVect().getOrigine().getX(), c.getVect().getOrigine().getY(), c.getVect().getArrive().getX(), c.getVect().getArrive().getY());
            ((Graphics2D)g).fillOval(c.getVect().getArrive().getX(), c.getVect().getArrive().getY(), 10, 10);
        }
    }

    public void drawTargets(Graphics g) {
        for(Target c : game.getCiblesActives()) {
            ((Graphics2D)g).draw(c.getHitbox().getContenu());

            g.drawImage(c.getImgChar().getSprite(), c.getActualPos().getX(), c.getActualPos().getY(), null);
            
            g.setColor(Color.RED);
            ((Graphics2D)g).drawLine(c.getVect().getOrigine().getX(), c.getVect().getOrigine().getY(), c.getVect().getArrive().getX(), c.getVect().getArrive().getY());
            ((Graphics2D)g).fillOval(c.getVect().getArrive().getX(), c.getVect().getArrive().getY(), 10, 10);
        }
    }

}
