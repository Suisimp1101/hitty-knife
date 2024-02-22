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

        BufferedImage imageErreur = LoadImage.erreur.getSprite(); //à changer, contient l'image d'erreur pour initialiser les images de sélection de mode de jeu
        solo = new JLabel(new ImageIcon(LoadImage.erreur.getSprite()));
        solo.setVisible(true);
        solo.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                initialiazeGame(GameMode.SOLO);
            }
        });

        coop = new JLabel(new ImageIcon(imageErreur));
        coop.setVisible(true);
        coop.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                System.exit(0); //pour le moment ferme le jeu étant donnée que le mode n'est pas implémenté
                initialiazeGame(GameMode.COOP);
            }
        });

        versus = new JLabel(new ImageIcon(imageErreur));
        versus.setVisible(true);
        versus.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                System.exit(0); //pour le moment ferme le jeu étant donnée que le mode n'est pas implémenté
                initialiazeGame(GameMode.VERSUS);
            }
        });

        followMode = new JLabel(new ImageIcon(imageErreur));
        followMode.setVisible(true);
        followMode.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                System.exit(0); //pour le moment ferme le jeu étant donnée que le mode n'est pas implémenté
                initialiazeGame(GameMode.FOLLOWMODE);
            }
        });


        retour.setBounds(50, height - 100, 100, 100);
        add(retour);

        solo.setBounds(width/4, height/2, 200, 200);
        add(solo);

        coop.setBounds(width/4 + 300, height/2, 200, 200);
        add(coop);

        versus.setBounds(width/4 + 600, height/2, 200, 200);
        add(versus);

        followMode.setBounds(width/4 + 900, height/2, 200, 200);
        add(followMode);

        selectionText = new JLabel("Choisissez le mode de jeu");
        selectionText.setBounds(width/2 - 350, 100, 1000, 40);
        selectionText.setFont(font.deriveFont(Font.PLAIN, 30f));
        add(selectionText);
    }

    public void initialiazeGame(GameMode mode) {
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
    } 
}
