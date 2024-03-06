package src.controller;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import src.model.GameState;
import src.view.Sounds;

public class SoloController implements KeyListener{
    GameState game;

    public SoloController(GameState g){
        game = g;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_SPACE && GameState.getCouteauActif().get(0).isRotating()){
            if (GameState.getCouteauActif().size()>0){
                Sounds.playKnifeThrowSound();
                GameState.getCouteauActif().get(0).launchKnife();
            }

        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
}