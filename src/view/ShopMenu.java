package src.view;

import src.model.Purchasable;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;


public class ShopMenu extends JPanel {
    private JLabel retour,place1,place2,place3,player,leftarrow,rightarrow,shopText;
    private Font font;
    private int currency;
    private int index = 0;
    private ImageIcon chosenPlayerImage = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/play.png");
    private Purchasable[] products = Purchasable.values();
    private int[] availableList = new int[products.length+6];
    int choosingPlayer = 0;
    private String textPlace1name = products[index].getName();
    private String textPlace1 = (availableList[index+6]==0)?String.valueOf(products[index].getPrice()):(((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur1|":"Disponible|")+((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur2":"Disponible"));
    private String textPlace2name = products[(index+1)% products.length].getName();
    private String textPlace2 = (availableList[(index+1)% products.length+6]==0)?String.valueOf(products[(index+1)% products.length].getPrice()):(((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur1|":"Disponible|")+((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur2":"Disponible"));
    private String textPlace3name = products[(index+2)% products.length].getName();
    private String textPlace3 = (availableList[(index+2)% products.length+6]==0)?String.valueOf(products[(index+2)% products.length].getPrice()):(((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur1|":"Disponible|")+((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur2":"Disponible"));

    public ShopMenu(int width, int height) {

        setLayout(null);
        setPreferredSize(new Dimension(width, height));
        setVisible(true);

        ShopMenu shop = this;

        try{
            font = Font.createFont(Font.TRUETYPE_FONT, Thread.currentThread().getContextClassLoader().getResourceAsStream(Window.BASE+Window.TEXTUREPACK+"Fonts/upheavtt.ttf"));
            font = font.deriveFont(80.0f);
            Scanner scanData = new Scanner(new File(Window.BASE+"Data/ShopData"));
            int i = 0;
            while(scanData.hasNext()){
                availableList[i]=Integer.valueOf(scanData.nextLine().split(":")[1]);
                i++;
            }
            scanData.close();
            textPlace1name = products[index].getName();
            textPlace1 = (availableList[index+6]==0)?String.valueOf(products[index].getPrice()):(((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur1|":"Disponible|")+((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur2":"Disponible"));
            textPlace2name = products[(index+1)% products.length].getName();
            textPlace2 = (availableList[(index+1)% products.length+6]==0)?String.valueOf(products[(index+1)% products.length].getPrice()):(((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur1|":"Disponible|")+((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur2":"Disponible"));
            textPlace3name = products[(index+2)% products.length].getName();
            textPlace3 = (availableList[(index+2)% products.length+6]==0)?String.valueOf(products[(index+2)% products.length].getPrice()):(((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur1|":"Disponible|")+((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur2":"Disponible"));
        } catch (FileNotFoundException e){
            try{
                (new File(Window.BASE+"Data/ShopData")).createNewFile();
                PrintWriter writerDataScore = new PrintWriter(Window.BASE+"Data/ShopData");
                writerDataScore.println("CURRENTKNIFE1:" + 14);
                writerDataScore.println("CURRENTKNIFE2:" + 14);
                writerDataScore.println("CURRENTPARTICLE1:" + 6);
                writerDataScore.println("CURRENTPARTICLE2:" + 6);
                writerDataScore.println("CURRENTCOLOR1:" + 12);
                writerDataScore.println("CURRENTCOLOR2:" + 12);
                for(Purchasable i : products){
                    if(i==Purchasable.DEFAULTKNIFE){
                        writerDataScore.println(i.getName()+":" + 1);
                    }else{
                        writerDataScore.println(i.getName()+":" + 0);
                    }
                }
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

        leftarrow = new JLabel(new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/play.png"));
        leftarrow.setVisible(true);
        leftarrow.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                index=(index-1)%products.length;
                repaint();
            }
        });

        place1 = new JLabel(new ImageIcon(products[index].getPurchasableImage().getSprite()));
        place1.setVisible(true);
        place1.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if(Economy.shopAction(index,currency,availableList,products,choosingPlayer)){
                    if(index<=2){availableList[2+choosingPlayer]=index;}else{
                    if(index<=6){availableList[4+choosingPlayer]=index;}else{
                    availableList[choosingPlayer]=index;}}
                    currency -= products[index].getPrice();
                    availableList[index+6]=1;
                    textPlace1 = (availableList[index+6]==0)?String.valueOf(products[index].getPrice()):(((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur1|":"Disponible|")+((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur2":"Disponible"));
                    textPlace2 = (availableList[(index+1)% products.length+6]==0)?String.valueOf(products[(index+1)% products.length].getPrice()):(((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur1|":"Disponible|")+((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur2":"Disponible"));
                    textPlace3 = (availableList[(index+2)% products.length+6]==0)?String.valueOf(products[(index+2)% products.length].getPrice()):(((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur1|":"Disponible|")+((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur2":"Disponible"));
                    repaint();
                }else{
                    textPlace1 = "ERREUR";
                    repaint();
                    new Timer().schedule(new TimerTask() {
                        public void run() {
                            textPlace1 = (availableList[index+6]==0)?String.valueOf(products[index].getPrice()):(((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur1|":"Disponible|")+((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur2":"Disponible"));
                            repaint();
                        }
                    }, 1000);
                }
                repaint();
            }
        });

        place2 = new JLabel(new ImageIcon(products[(index+1)%products.length].getPurchasableImage().getSprite()));
        place2.setVisible(true);
        place2.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if(Economy.shopAction((index+1)%products.length,currency,availableList,products,choosingPlayer)){
                    if((index+1)%products.length<=2){availableList[2+choosingPlayer]=(index+1)%products.length;}else{
                        if((index+1)%products.length<=6){availableList[4+choosingPlayer]=(index+1)%products.length;}else{
                            availableList[choosingPlayer]=(index+1)%products.length;}}
                    currency -= products[(index+1)%products.length].getPrice();
                    availableList[(index+1)%products.length+6]=1;
                    textPlace1 = (availableList[index+6]==0)?String.valueOf(products[index].getPrice()):(((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur1|":"Disponible|")+((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur2":"Disponible"));
                    textPlace2 = (availableList[(index+1)% products.length+6]==0)?String.valueOf(products[(index+1)% products.length].getPrice()):(((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur1|":"Disponible|")+((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur2":"Disponible"));
                    textPlace3 = (availableList[(index+2)% products.length+6]==0)?String.valueOf(products[(index+2)% products.length].getPrice()):(((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur1|":"Disponible|")+((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur2":"Disponible"));
                    repaint();
                }else{
                    textPlace2 = "ERREUR";
                    repaint();
                    new Timer().schedule(new TimerTask() {
                        public void run() {
                            textPlace2 = (availableList[(index+1)% products.length+6]==0)?String.valueOf(products[(index+1)% products.length].getPrice()):(((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur1|":"Disponible|")+((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur2":"Disponible"));
                            repaint();
                        }
                    }, 1000);
                }
                repaint();
            }
        });

        place3 = new JLabel(new ImageIcon(products[(index+2)%products.length].getPurchasableImage().getSprite()));
        place3.setVisible(true);
        place3.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if(Economy.shopAction((index+2)%products.length,currency,availableList,products,choosingPlayer)){
                    if((index+2)%products.length<=2){availableList[2+choosingPlayer]=(index+2)%products.length;}else{
                        if((index+2)%products.length<=6){availableList[4+choosingPlayer]=(index+2)%products.length;}else{
                            availableList[choosingPlayer]=(index+2)%products.length;}}
                    currency -= products[(index+2)%products.length].getPrice();
                    availableList[(index+2)%products.length+6]=1;
                    textPlace1 = (availableList[index+6]==0)?String.valueOf(products[index].getPrice()):(((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur1|":"Disponible|")+((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur2":"Disponible"));
                    textPlace2 = (availableList[(index+1)% products.length+6]==0)?String.valueOf(products[(index+1)% products.length].getPrice()):(((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur1|":"Disponible|")+((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur2":"Disponible"));
                    textPlace3 = (availableList[(index+2)% products.length+6]==0)?String.valueOf(products[(index+2)% products.length].getPrice()):(((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur1|":"Disponible|")+((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur2":"Disponible"));
                    repaint();
                }else{
                    textPlace3 = "ERREUR";
                    repaint();
                    new Timer().schedule(new TimerTask() {
                        public void run() {
                            textPlace3 = (availableList[(index+2)% products.length+6]==0)?String.valueOf(products[(index+2)% products.length].getPrice()):(((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur1|":"Disponible|")+((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur2":"Disponible"));
                            repaint();
                        }
                    }, 1000);
                }
                repaint();
            }
        });

        rightarrow = new JLabel(new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/play.png"));
        rightarrow.setVisible(true);
        rightarrow.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                index=(index+1)%products.length;
                repaint();
            }
        });

        player = new JLabel(chosenPlayerImage);
        player.setVisible(true);
        player.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                choosingPlayer= (choosingPlayer+1)%2;
                if(choosingPlayer%2==0){
                    chosenPlayerImage = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/play.png");
                }else{
                    chosenPlayerImage = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png");
                }
                repaint();
            }
        });

        retour.setBounds((int)(width/38.4), (int)(height/1.16), width/14, (int)(height/10.8));
        add(retour);

        place1.setBounds(5*width/22, (int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(place1);

        place2.setBounds(9*width/22, (int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(place2);

        place3.setBounds(13*width/22, (int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(place3);

        player.setBounds(width/11, 2*(int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(player);

        leftarrow.setBounds(width/11, (int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(leftarrow);

        rightarrow.setBounds(18*width/22, (int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(rightarrow);

        shopText = new JLabel("BOUTIQUE");
        shopText.setForeground(Color.WHITE);
        shopText.setBounds(3*width/8, (int)(height/30), (int)(width/3), height/12);
        shopText.setFont(font);
        add(shopText);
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
        g.drawString("Vous avez : " + currency, 3*Board.tailleEcran.width/7, (int)(Board.tailleEcran.height/8));
        g.drawString(textPlace1, (int)Math.round(place1.getBounds().getLocation().getX()+place1.getWidth()/10), (int)Math.round(place1.getBounds().getLocation().getY() + 2*place1.getHeight()));
        g.drawString(textPlace1name, (int)Math.round(place1.getBounds().getLocation().getX()+place1.getWidth()/10), (int)Math.round(place1.getBounds().getLocation().getY() + place1.getHeight()));
        g.drawString(textPlace2, (int)Math.round(place2.getBounds().getLocation().getX()+place2.getWidth()/10), (int)Math.round(place2.getBounds().getLocation().getY() + 2*place2.getHeight()));
        g.drawString(textPlace2name, (int)Math.round(place2.getBounds().getLocation().getX()+place2.getWidth()/10), (int)Math.round(place2.getBounds().getLocation().getY() + place2.getHeight()));
        g.drawString(textPlace3, (int)Math.round(place3.getBounds().getLocation().getX()+place3.getWidth()/10), (int)Math.round(place3.getBounds().getLocation().getY() + 2*place3.getHeight()));
        g.drawString(textPlace3name, (int)Math.round(place3.getBounds().getLocation().getX()+place3.getWidth()/10), (int)Math.round(place3.getBounds().getLocation().getY() + place3.getHeight()));
    }
}
