package src.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * PauseMenu class creates a JPanel representing the pause menu in the game.
 * It contains buttons to resume the game, go back to the main menu, or exit the game.
 */
public class PauseMenu extends JPanel {
    private Board board;
    private JLabel resumeLabel;
    private JLabel menuLabel;
    private JLabel exitLabel;

    /**
     * Constructs a PauseMenu panel with buttons to resume, go to the menu, or exit the game.
     *
     * @param board the game board associated with this pause menu.
     */
    public PauseMenu(Board board) {
        this.board = board;
        int screenHeight = (int) Board.tailleEcran.getHeight();
        int screenWidth = (int) Board.tailleEcran.getWidth();
        
        // Load and resize icons for buttons
        ImageIcon resumeIcon = new ImageIcon(LoadImage.resize(LoadImage.resumeButton.getSprite(), (int) (screenWidth / 10.21), (int) (screenHeight / 23.48)));
        ImageIcon selectedResumeIcon = new ImageIcon(LoadImage.resize(LoadImage.selectedResumeButton.getSprite(), (int) (screenWidth / 8.9), (int) (screenHeight / 23.48)));
        ImageIcon menuIcon = new ImageIcon(LoadImage.resize(LoadImage.menuButton.getSprite(), (int) (screenWidth / 16), (int) (screenHeight / 23.48)));
        ImageIcon selectedMenuIcon = new ImageIcon(LoadImage.resize(LoadImage.selectedMenuButton.getSprite(), (int) (screenWidth / 12.97), (int) (screenHeight / 23.48)));
        ImageIcon exitIcon = new ImageIcon(LoadImage.resize(LoadImage.exitButton.getSprite(), (int) (screenWidth / 16), (int) (screenHeight / 23.48)));
        ImageIcon selectedExitIcon = new ImageIcon(LoadImage.resize(LoadImage.selectedExitButton.getSprite(), (int) (screenWidth / 12.97), (int) (screenHeight / 23.48)));

        // Create JLabels for buttons
        resumeLabel = new JLabel(resumeIcon);
        menuLabel = new JLabel(menuIcon);
        exitLabel = new JLabel(exitIcon);

        int width = (int) Board.tailleEcran.getWidth();
        int height = (int) Board.tailleEcran.getHeight();

        // Configure panel properties
        setLayout(null);
        setPreferredSize(new Dimension(width, height));
        setOpaque(false);
        setVisible(true);

        // Set bounds for buttons and make them visible
        resumeLabel.setBounds((int) (width / 2.23), (int) (height / 1.91), 200, 46);
        resumeLabel.setVisible(true);
        menuLabel.setBounds((int) (width / 2.23), (int) (height / 1.69), 200, 46);
        menuLabel.setVisible(true);
        exitLabel.setBounds((int) (width / 2.23), (int) (height / 1.51), 200, 46);
        exitLabel.setVisible(true);

        // Add labels to the panel
        add(resumeLabel);
        add(menuLabel);
        add(exitLabel);

        // Add mouse listeners for resume button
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

        // Add mouse listeners for menu button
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

        // Add mouse listeners for exit button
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

    /**
     * Resumes the game by calling the board's resumeGame method.
     */
    private void resumeGame() {
        board.resumeGame();
    }

    /**
     * Returns to the main menu by calling the board's backToMenu method.
     */
    private void backToMenu() {
        board.backToMenu();
    }

    /**
     * Exits the game by calling the board's exitGame method.
     */
    private void exitGame() {
        board.exitGame();
    }
}