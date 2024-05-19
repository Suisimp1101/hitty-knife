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

/**
 * A class that makes up the panel to choose the game mode
 */
public class SelectionMenu extends JPanel {
    private JLabel retour,solo,coop,versus,followMode,selectionText,currencyText;

    BufferedImage imageErreur = LoadImage.erreur.getSprite(); //contient l'image d'erreur pour initialiser les images de sélection de mode de jeu
    private ImageIcon soloIcon = new ImageIcon(LoadImage.soloButton.getSprite());
    private ImageIcon coopIcon = new ImageIcon(LoadImage.coopButton.getSprite());
    private ImageIcon versusIcon = new ImageIcon(LoadImage.versusButton.getSprite());
    private ImageIcon followModeIcon = new ImageIcon(LoadImage.followButton.getSprite());
    private Font font;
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
            font = Font.createFont(Font.TRUETYPE_FONT, Thread.currentThread().getContextClassLoader().getResourceAsStream(Window.BASE+Window.TEXTUREPACK+"Fonts/upheavtt.ttf"));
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
            font = Font.createFont(Font.TRUETYPE_FONT, Thread.currentThread().getContextClassLoader().getResourceAsStream(Window.BASE+Window.TEXTUREPACK+"Fonts/upheavtt.ttf"));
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


        retour.setBounds((int)(width/38.4), (int)(height/1.16), width/14, (int)(height/10.8));
        add(retour);

        solo.setBounds(width/10, (int)(height/2.6), (int)(width/5.49), (int)(height/4.32));
        add(solo);

        coop.setBounds((int)(width/3.24), (int)(height/2.6), (int)(width/5.49), (int)(height/4.32));
        add(coop);

        versus.setBounds((int)(width/1.93), (int)(height/2.6), (int)(width/5.49), (int)(height/4.32));
        add(versus);

        followMode.setBounds((int)(width/1.38), (int)(height/2.6), (int)(width/5.49), (int)(height/4.32));
        add(followMode);

        selectionText = new JLabel("Choisissez le mode de jeu");
        selectionText.setForeground(Color.WHITE);
        selectionText.setBounds(width/8, (int)(height/10.8), (int)(width/0.96), height/12);
        selectionText.setFont(font);
        add(selectionText);

        currencyText = new JLabel("vous avez : " + currency +" pieces");
        currencyText.setForeground(Color.WHITE);
        currencyText.setBounds(400, 200, 1500, 40);
        currencyText.setFont(font);
        add(currencyText);
    }

    /**
     * change the screen and launch the board with the selected mode
     * @param mode the selected game mode
     */ 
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
        g.drawImage(LoadImage.menuSelection.getSprite(), 0, 0, null);
        drawMaxScore(g);
    } 

    /**
     * draw the max score for all the game mode
     */
    public void drawMaxScore(Graphics g){
        g.setColor(Color.WHITE);
        g.setFont(font.deriveFont(30.0f));
        g.drawString("Max Score : "+scoreSOLO, (int)Math.round(solo.getBounds().getLocation().getX()+solo.getWidth()/10), (int)Math.round(solo.getBounds().getLocation().getY() + solo.getHeight()));
        g.drawString("Max Score : "+scoreCOOP, (int)Math.round(coop.getBounds().getLocation().getX()+coop.getWidth()/10), (int)Math.round(coop.getBounds().getLocation().getY() + coop.getHeight()));
        g.drawString("Max Score : "+scoreVERSUS, (int)Math.round(versus.getBounds().getLocation().getX()+versus.getWidth()/10), (int)Math.round(versus.getBounds().getLocation().getY() + versus.getHeight()));
        g.drawString("Max Score : "+scoreFOLLOW, (int)Math.round(followMode.getBounds().getLocation().getX()+followMode.getWidth()/10), (int)Math.round(followMode.getBounds().getLocation().getY() + followMode.getHeight()));
    }
}

