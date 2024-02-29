package src.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsConfigTemplate;

import javax.swing.JPanel;
import javax.swing.Timer;

import src.controller.ControllerCouteau;
import src.model.GameState;
import src.model.GameMode;
import src.model.Entite.Knife;
import src.model.Entite.Target;
import src.model.Entite.Unit;

public class Board extends JPanel{
    GameState game;
    public static Dimension tailleEcran = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
    ControllerCouteau controller;

    public Board(GameMode mode){
        switch(mode) {
            case SOLO :
                game = new GameState(mode);
                this.update();
                controller = new ControllerCouteau(game);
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
        HUD(g);
    
        g.drawOval(Unit.point.getX()-10, Unit.point.getY()-10, 20, 20); //debug Bezier
        g.drawOval(Knife.point.getX()-10, Knife.point.getY()-10, 20, 20); //debug Bezier Knife
    }


    /*
     * fonction s'occupant de draw le couteau 
     */
    public void drawCut(Graphics g){
        for(Knife c : game.getCouteauActif()) {
            g.setColor(Color.BLACK);
            //((Graphics2D)g).draw(c.getHitbox().getContenu());
            g.drawImage(LoadImage.rotate(c.getImgChar().getSprite(), c.getActualRotation()), c.getActualPos().getX(), c.getActualPos().getY(), null);
            g.setColor(Color.RED);
            //((Graphics2D)g).drawLine(c.getVect().getOrigine().getX(), c.getVect().getOrigine().getY(), c.getVect().getArrive().getX(), c.getVect().getArrive().getY());
            //((Graphics2D)g).fillOval(c.getVect().getArrive().getX(), c.getVect().getArrive().getY(), 10, 10);
        }
    }

    public void drawTargets(Graphics g) {
        for(Target c : game.getCiblesActives()) {
            //((Graphics2D)g).draw(c.getHitbox().getContenu());

            g.drawImage(c.getImgChar().getSprite(), c.getActualPos().getX(), c.getActualPos().getY(), null);
            
            g.setColor(Color.RED);
            //((Graphics2D)g).drawLine(c.getVect().getOrigine().getX(), c.getVect().getOrigine().getY(), c.getVect().getArrive().getX(), c.getVect().getArrive().getY());
            //((Graphics2D)g).fillOval(c.getVect().getArrive().getX(), c.getVect().getArrive().getY(), 10, 10);
        }
    }

    public void HUD(Graphics g) {
        int xLives = 1700;
        int yLives = 1000;
        int xScore = 1700;
        int yScore = 100;
        for (int i=0; i<game.getCouteauActif().size(); i++){
            // draw life (number of knife)
            for (int j=0; j<game.getLives(i); j++){
                g.drawImage(LoadImage.imgHeart.getSprite(), xLives, yLives, null);
                xLives+=LoadImage.imgHeart.getSprite().getWidth();
            }
            xLives=1700;
            yLives-=LoadImage.imgHeart.getSprite().getHeight();

            
            // draw score
            g.setColor(Color.black);
            g.fillRect(xScore-5, yScore-18, 100, 30);
            g.setColor(Color.white);
            g.drawString("Joueur " +(i+1)+" : "+game.getScore()[i], xScore, yScore);
            yScore += 100;

        }

        // draw life of target
        for (int i=0; i<game.getCiblesActives().size(); i++){
            int xTarget = game.getCiblesActives().get(i).getActualPos().getX() + (game.getCiblesActives().get(i).getImgChar().getSprite().getWidth()/2 - LoadImage.imgHeart.getSprite().getWidth()*game.getCiblesActives().get(i).getPv()/2);
            int yTarget = game.getCiblesActives().get(i).getActualPos().getY() - LoadImage.imgHeart.getSprite().getHeight() ;
            for (int j=0; j<game.getCiblesActives().get(i).getPv(); j++){
                g.drawImage(LoadImage.imgHeart.getSprite(), xTarget, yTarget, null);
                xTarget+=LoadImage.imgHeart.getSprite().getWidth();
            }
        }
    }

}
