package src.controller;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import src.model.GameState;
import src.view.Sounds;

/*
* Controller pour le mode Solo, permet de lancer le couteau en une pression sur espace
*/
public class SoloController implements KeyListener{
    GameState game;

    public SoloController(GameState g){
        game = g;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_SPACE && game.getCouteauActif().get(0).isRotating()){
            if (!game.getCouteauActif().isEmpty()){
                Sounds.playKnifeThrowSound();
                game.getCouteauActif().get(0).launchKnife();
            }

        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
}