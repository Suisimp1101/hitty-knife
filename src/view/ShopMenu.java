package src.view;

import src.model.GameMode;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class ShopMenu extends JPanel {
    private JLabel retour,targetsize,knifesize,moneygain,firstknife,speedyknife,shopText,currencyText;

    final private ImageIcon targetSizeIcon = new ImageIcon(LoadImage.couteau.getSprite());
    final private ImageIcon knifeSizeIcon = new ImageIcon(LoadImage.couteau.getSprite());
    final private ImageIcon moneyGainIcon = new ImageIcon(LoadImage.couteau.getSprite());
    final private ImageIcon firstKnifeIcon = new ImageIcon(LoadImage.couteau.getSprite());
    final private ImageIcon speedyKnifeIcon = new ImageIcon(LoadImage.couteau.getSprite());
    private Font font;
    private int targetSizeLevel;
    private int knifeSizeLevel;
    private int moneyGainLevel;
    private int currentKnife1;
    private int currentKnife2;
    private int firstknifeAvailable;
    private int speedyknifeAvailable;
    private int currency;

    public ShopMenu(int width, int height) {

        setLayout(null);
        setPreferredSize(new Dimension(width, height));
        setVisible(true);

        ShopMenu shop = this;

        try{
            font = Font.createFont(Font.TRUETYPE_FONT, Thread.currentThread().getContextClassLoader().getResourceAsStream(Window.BASE+Window.TEXTUREPACK+"Fonts/upheavtt.ttf"));
            font = font.deriveFont(80.0f);
            Scanner scanData = new Scanner(new File(Window.BASE+"Data/ShopData"));
            currentKnife1 = Integer.valueOf(scanData.nextLine().split(":")[1]);
            currentKnife2 = Integer.valueOf(scanData.nextLine().split(":")[1]);
            targetSizeLevel = Integer.valueOf(scanData.nextLine().split(":")[1]);
            knifeSizeLevel = Integer.valueOf(scanData.nextLine().split(":")[1]);
            moneyGainLevel = Integer.valueOf(scanData.nextLine().split(":")[1]);
            firstknifeAvailable = Integer.valueOf(scanData.nextLine().split(":")[1]);
            speedyknifeAvailable = Integer.valueOf(scanData.nextLine().split(":")[1]);
            scanData.close();
        } catch (FileNotFoundException e){
            try{
                (new File(Window.BASE+"Data/ShopData")).createNewFile();
                PrintWriter writerDataScore = new PrintWriter(Window.BASE+"Data/ShopData");
                writerDataScore.println("CURRENT1:" + 5);
                writerDataScore.println("CURRENT2:" + 5);
                writerDataScore.println("TARGETSIZE:" + 0);
                writerDataScore.println("KNIFESIZE:" + 0);
                writerDataScore.println("MONEYGAIN:" + 0);
                writerDataScore.println("FIRSTKNIFE:" + 1);
                writerDataScore.println("SPEEDYKNIFE:" + 0);
                writerDataScore.close();
            } catch (Exception error){
                System.out.println(e.getMessage());
            }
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
                shop.setVisible(false);
                Window frame = (Window) SwingUtilities.getWindowAncestor(shop);
                frame.getContentPane().remove(shop);
                frame.add(new StartMenu(width, height));
            }

            public void mouseEntered(MouseEvent e) {
                retour.setForeground(Color.GRAY);
            }

            public void mouseExited(MouseEvent e) {
                retour.setForeground(Color.BLACK);
            }
        });

        targetsize = new JLabel(targetSizeIcon);
        targetsize.setVisible(true);
        targetsize.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                currency -= Economy.shopAction(2,currency);
                //Sounds.playSelectedSound(); mettre son "acheté"
                //Rafraichir le magasin
            }
        });

        knifesize = new JLabel(knifeSizeIcon);
        knifesize.setVisible(true);
        knifesize.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                currency -= Economy.shopAction(3,currency);
                //Sounds.playSelectedSound(); mettre son "acheté"
                //Rafraichir le magasin
            }
        });

        moneygain = new JLabel(moneyGainIcon);
        moneygain.setVisible(true);
        moneygain.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                currency -= Economy.shopAction(4,currency);
                //Sounds.playSelectedSound(); mettre son "acheté"
                //Rafraichir le magasin
            }
        });

        firstknife = new JLabel(firstKnifeIcon);
        firstknife.setVisible(true);
        firstknife.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                currency -= Economy.shopAction(5,currency);
                //Sounds.playSelectedSound(); mettre son "acheté"
                //Rafraichir le magasin
            }
        });

        speedyknife = new JLabel(speedyKnifeIcon);
        speedyknife.setVisible(true);
        speedyknife.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                Economy.shopAction(6,currency);
                //Sounds.playSelectedSound(); mettre son "acheté"
                //Rafraichir le magasin
            }
        });

        //Rajouter un bouton par objet dans la boutique


        retour.setBounds((int)(width/38.4), (int)(height/1.16), width/14, (int)(height/10.8));
        add(retour);

        targetsize.setBounds(width/11, (int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(targetsize);

        knifesize.setBounds(9*width/22, (int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(knifesize);

        moneygain.setBounds(16*width/22, (int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(moneygain);

        firstknife.setBounds(width/11, 2*(int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(firstknife);

        speedyknife.setBounds(9*width/22, 2*(int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(speedyknife);

        shopText = new JLabel("BOUTIQUE");
        shopText.setForeground(Color.WHITE);
        shopText.setBounds(3*width/8, (int)(height/30), (int)(width/3), height/12);
        shopText.setFont(font);
        add(shopText);

        currencyText = new JLabel("Vous avez : " + currency);
        currencyText.setForeground(Color.WHITE);
        currencyText.setBounds(3*width/10, (int)(height/11), (int)(width/2), height/12);
        currencyText.setFont(font);
        add(currencyText);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(new Color(22, 34, 201));
        drawShop(g);
    }

    public void drawShop(Graphics g){
        g.setColor(Color.WHITE);
        g.setFont(font.deriveFont(30.0f));
        g.drawString(targetSizeLevel+"/5", (int)Math.round(targetsize.getBounds().getLocation().getX()+targetsize.getWidth()/10), (int)Math.round(targetsize.getBounds().getLocation().getY() + targetsize.getHeight()));
        g.drawString(knifeSizeLevel+"/5", (int)Math.round(knifesize.getBounds().getLocation().getX()+knifesize.getWidth()/10), (int)Math.round(knifesize.getBounds().getLocation().getY() + knifesize.getHeight()));
        g.drawString(moneyGainLevel+"/5", (int)Math.round(moneygain.getBounds().getLocation().getX()+moneygain.getWidth()/10), (int)Math.round(moneygain.getBounds().getLocation().getY() + moneygain.getHeight()));
        g.drawString(((currentKnife1==5)?"Joueur1":"Disponible")+(((currentKnife2==5)?"|Joueur2":"|Disponible")), (int)Math.round(firstknife.getBounds().getLocation().getX()+firstknife.getWidth()/10), (int)Math.round(firstknife.getBounds().getLocation().getY() + firstknife.getHeight()));
        g.drawString((speedyknifeAvailable==1)?((((currentKnife1==6)?"Joueur1":"Disponible")+((currentKnife2==6)?"|Joueur2":"|Disponible"))):"4000$", (int)Math.round(speedyknife.getBounds().getLocation().getX()+speedyknife.getWidth()/10), (int)Math.round(speedyknife.getBounds().getLocation().getY() + speedyknife.getHeight()));
    }
}
