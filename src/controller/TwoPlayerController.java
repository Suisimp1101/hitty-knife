package src.controller;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import src.model.GameState;
import src.view.Sounds;

/*
 * Controller pour les mode Coop et Versus, permet de lancer les couteaux en une pression sur 'a' ou 'p'
*/
public class TwoPlayerController implements KeyListener{
    GameState game;

    public TwoPlayerController(GameState g){
        game = g;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_A && game.getCouteauActif().get(0).isRotating()){
            if (!game.getCouteauActif().isEmpty()){
                Sounds.playKnifeThrowSound();
                game.getCouteauActif().get(0).launchKnife();
            }
        } else if(e.getKeyCode() == KeyEvent.VK_P && game.getCouteauActif().get(1).isRotating()){
            if (!game.getCouteauActif().isEmpty()){
                Sounds.playKnifeThrow2Sound();
                game.getCouteauActif().get(1).launchKnife();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
}