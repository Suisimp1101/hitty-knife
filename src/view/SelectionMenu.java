package src.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import src.model.GameMode;

public class SelectionMenu extends JPanel {
    private JLabel retour,solo,coop,versus,followMode,selectionText;

    BufferedImage imageErreur = LoadImage.erreur.getSprite(); //contient l'image d'erreur pour initialiser les images de sélection de mode de jeu
    private ImageIcon soloIcon = new ImageIcon(LoadImage.soloButton.getSprite());
    private ImageIcon coopIcon = new ImageIcon(LoadImage.coopButton.getSprite());
    private ImageIcon versusIcon = new ImageIcon(LoadImage.versusButton.getSprite());
    private ImageIcon followModeIcon = new ImageIcon(imageErreur);

    public SelectionMenu(int width, int height) {
        setLayout(null);
        setPreferredSize(new Dimension(width, height));
        setVisible(true);

        SelectionMenu s = this;

        Font font = new Font("Arial", Font.PLAIN, 12);

        retour = new JLabel("Retour");
        retour.setFont(font.deriveFont(Font.PLAIN, 30f));
        retour.setVisible(true);
        retour.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                Sounds.stopModeSound();
                s.setVisible(false);
                Window frame = (Window) SwingUtilities.getWindowAncestor(s);
                frame.getContentPane().remove(s);
                frame.add(new StartMenu(width, height));
            }

            public void mouseEntered(MouseEvent e) {
                retour.setForeground(Color.GRAY);
            }

            public void mouseExited(MouseEvent e) {
                retour.setForeground(Color.BLACK);
            }
        });

        solo = new JLabel(soloIcon);
        solo.setVisible(true);
        solo.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                initializeGame(GameMode.SOLO);
                Sounds.stopModeSound();
                Sounds.playSelectedSound();
                Sounds.playLevelOneSound();
            }
        });

        coop = new JLabel(coopIcon);
        coop.setVisible(true);
        coop.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                initializeGame(GameMode.COOP);
                Sounds.stopModeSound();
                Sounds.playSelectedSound();
                Sounds.playTwoPlayersSound();
            }
        });

        versus = new JLabel(versusIcon);
        versus.setVisible(true);
        versus.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                initializeGame(GameMode.VERSUS);
                Sounds.stopModeSound();
                Sounds.playSelectedSound();
                Sounds.playTwoPlayersSound(); //à changer peut-etre par un son de VS
            }
        });

        followMode = new JLabel(followModeIcon);
        followMode.setVisible(true);
        followMode.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                System.exit(0); //pour le moment ferme le jeu étant donnée que le mode n'est pas implémenté
                initializeGame(GameMode.FOLLOWMODE);
            }
        });


        retour.setBounds(50, height - 150, 100, 100);
        add(retour);

        solo.setBounds(width/10, height/2 - 125, 350, 250);
        add(solo);

        coop.setBounds(width/10 + 400, height/2 - 125, 350, 250);
        add(coop);

        versus.setBounds(width/10 + 800, height/2 - 125, 350, 250);
        add(versus);

        followMode.setBounds(width/10 + 1200, height/2 - 125, 350, 250);
        add(followMode);

        selectionText = new JLabel("Choisissez le mode de jeu (Seuls les modes solo et V.S sont actuellement disponibles)");
        selectionText.setForeground(Color.WHITE);
        selectionText.setBounds(400, 100, 2000, 40);
        selectionText.setFont(font.deriveFont(Font.PLAIN, 30f));
        add(selectionText);
    }

    public void initializeGame(GameMode mode) {
        setVisible(false);
        Window frame = (Window) SwingUtilities.getWindowAncestor(this);
        frame.getContentPane().remove(this);
        Board board = new Board(mode); // Create an instance of Board
        frame.add(board);
        board.requestFocusInWindow(); // Request focus for the Board component 
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(new Color(22, 34, 201));
    } 
}
