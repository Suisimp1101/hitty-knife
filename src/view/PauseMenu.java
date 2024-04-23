package src.view;

import javax.swing.*;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PauseMenu extends JPanel {
    private Board board;
    private JLabel resumeLabel;
    private JLabel menuLabel;
    private JLabel exitLabel;

    public PauseMenu(Board board) {
        this.board = board;
        
        ImageIcon resumeIcon = new ImageIcon(LoadImage.resumeButton.getSprite());
        ImageIcon menuIcon = new ImageIcon(LoadImage.menuButton.getSprite());
        ImageIcon exitIcon = new ImageIcon(LoadImage.exitButton.getSprite());
        ImageIcon selectedResumeIcon = new ImageIcon(LoadImage.selectedResumeButton.getSprite());
        ImageIcon selectedMenuIcon = new ImageIcon(LoadImage.selectedMenuButton.getSprite());
        ImageIcon selectedExitIcon = new ImageIcon(LoadImage.selectedExitButton.getSprite());


        resumeLabel = new JLabel(resumeIcon);
        menuLabel = new JLabel(menuIcon);
        exitLabel = new JLabel(exitIcon);

        int width = (int)Board.tailleEcran.getWidth();
        int height = (int)Board.tailleEcran.getHeight();


        setLayout(null);
        setPreferredSize(new Dimension(width, height));
        setOpaque(false);
        setVisible(true);

        resumeLabel.setBounds((int)(width/2.23), (int)(height/1.91), 200, 46);
        resumeLabel.setVisible(true);
        menuLabel.setBounds((int)(width/2.23), (int)(height/1.69), 200, 46);
        menuLabel.setVisible(true);
        exitLabel.setBounds((int)(width/2.23), (int)(height/1.51), 200, 46);
        exitLabel.setVisible(true);

        add(resumeLabel);
        add(menuLabel);
        add(exitLabel);

        resumeLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                resumeGame();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                resumeLabel.setIcon(selectedResumeIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                resumeLabel.setIcon(resumeIcon);
            }
        });        

        menuLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                backToMenu();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                menuLabel.setIcon(selectedMenuIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                menuLabel.setIcon(menuIcon);
            }
        });     

        exitLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                exitGame();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                exitLabel.setIcon(selectedExitIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                exitLabel.setIcon(exitIcon);
            }
        });     
    }

    private void resumeGame() {
        board.resumeGame();
    }

    private void backToMenu() {
        board.backToMenu();
    }

    private void exitGame() {
        board.exitGame();
    }
}