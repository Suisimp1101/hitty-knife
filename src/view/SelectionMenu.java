package src.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import src.model.GameMode;

public class SelectionMenu extends JPanel {
    private JLabel retour,solo,coop,versus,followMode,selectionText,currencyText;

    BufferedImage imageErreur = LoadImage.erreur.getSprite(); //contient l'image d'erreur pour initialiser les images de sélection de mode de jeu
    private ImageIcon soloIcon = new ImageIcon(LoadImage.soloButton.getSprite());
    private ImageIcon coopIcon = new ImageIcon(LoadImage.coopButton.getSprite());
    private ImageIcon versusIcon = new ImageIcon(LoadImage.versusButton.getSprite());
    private ImageIcon followModeIcon = new ImageIcon(imageErreur);
    private Font font;
    private Scanner scan;
    private int scoreSOLO;
    private int scoreCOOP;
    private int scoreVERSUS;
    private int scoreFOLLOW;
    private int currency;

    public SelectionMenu(int width, int height) {


        setLayout(null);
        setPreferredSize(new Dimension(width, height));
        setVisible(true);

        SelectionMenu s = this;

        try{
            font = Font.createFont(Font.TRUETYPE_FONT, Thread.currentThread().getContextClassLoader().getResourceAsStream(Window.BASE+"Fonts/upheavtt.ttf"));
            font = font.deriveFont(80.0f);
            Scanner scanData = new Scanner(new File(Window.BASE+"Data/ScoreData"));
            scoreSOLO = Integer.valueOf(scanData.nextLine().split(":")[1]);
            scoreCOOP = Integer.valueOf(scanData.nextLine().split(":")[1]);
            scoreVERSUS = Integer.valueOf(scanData.nextLine().split(":")[1]);
            scoreFOLLOW = Integer.valueOf(scanData.nextLine().split(":")[1]);
            scanData.close();
        } catch (FileNotFoundException e){
            scoreSOLO=0;
            scoreCOOP=0;
            scoreVERSUS=0;
            scoreFOLLOW=0;
        } catch (Exception e){
            System.out.println(e.getMessage());
        }

        
        try{
            font = Font.createFont(Font.TRUETYPE_FONT, Thread.currentThread().getContextClassLoader().getResourceAsStream(Window.BASE+"Fonts/upheavtt.ttf"));
            font = font.deriveFont(80.0f);
            Scanner scanData = new Scanner(new File(Window.BASE+"Data/CurrencyData"));
            currency = Integer.valueOf(scanData.nextLine().split(":")[1]);
            scanData.close();
        } catch (FileNotFoundException e){
            currency=0;
        } catch (Exception e){
            System.out.println(e.getMessage());
        }

        retour = new JLabel("Retour");
        retour.setFont(font.deriveFont(30.0f));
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
                initializeGame(GameMode.FOLLOWMODE);
                Sounds.stopModeSound();
                Sounds.playSelectedSound();
                Sounds.playLevelOneSound(); //à modifier plus tard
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

        selectionText = new JLabel("Choisissez le mode de jeu");
        selectionText.setForeground(Color.WHITE);
        selectionText.setBounds(400, 100, 2000, 40);
        selectionText.setFont(font);
        add(selectionText);

        currencyText = new JLabel("vous avez : " + currency +" pieces");
        currencyText.setForeground(Color.WHITE);
        currencyText.setBounds(400, 200, 1500, 40);
        currencyText.setFont(font);
        add(currencyText);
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
        drawMaxScore(g);
    } 

    public void drawMaxScore(Graphics g){
        g.setFont(font.deriveFont(30.0f));
        g.drawString("Max Score : "+scoreSOLO, (int)Math.round(solo.getBounds().getLocation().getX()+solo.getWidth()/5), (int)Math.round(solo.getBounds().getLocation().getY() + solo.getHeight()));
        g.drawString("Max Score : "+scoreCOOP, (int)Math.round(coop.getBounds().getLocation().getX()+coop.getWidth()/5), (int)Math.round(coop.getBounds().getLocation().getY() + coop.getHeight()));
        g.drawString("Max Score : "+scoreVERSUS, (int)Math.round(versus.getBounds().getLocation().getX()+versus.getWidth()/5), (int)Math.round(versus.getBounds().getLocation().getY() + versus.getHeight()));
        g.drawString("Max Score : "+scoreFOLLOW, (int)Math.round(followMode.getBounds().getLocation().getX()+followMode.getWidth()/5), (int)Math.round(followMode.getBounds().getLocation().getY() + followMode.getHeight()));
    }
}
