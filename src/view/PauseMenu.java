package src.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PauseMenu extends JPanel {
    private Board board;
    private JButton resumeButton;
    private JButton menuButton;
    private JButton exitButton;

    public PauseMenu(Board board) {
        this.board = board;

        // Load button icons
        ImageIcon resumeIcon = new ImageIcon(LoadImage.erreur.getSprite());
        ImageIcon menuIcon = new ImageIcon(LoadImage.erreur.getSprite());
        ImageIcon exitIcon = new ImageIcon(LoadImage.erreur.getSprite());

        // Create buttons with icons
        resumeButton = new JButton(resumeIcon);
        menuButton = new JButton(menuIcon);
        exitButton = new JButton(exitIcon);

        // Set fixed sizes for buttons
        Dimension buttonSize = new Dimension(100, 100);
        resumeButton.setPreferredSize(buttonSize);
        menuButton.setPreferredSize(buttonSize);
        exitButton.setPreferredSize(buttonSize);

        // Set layout to GridLayout to position buttons
        setLayout(new GridLayout(3, 1, 10, 10)); // 2 rows, 1 column, with 10px spacing

        add(resumeButton);
        add(menuButton);
        add(exitButton);

        resumeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resumeGame();
            }
        });

        menuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                backToMenu();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                exitGame();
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