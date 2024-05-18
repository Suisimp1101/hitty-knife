package src.view;

import src.model.Economy;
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

/**
 * Class for the shop
 */
public class ShopMenu extends JPanel {
    private JLabel retour,place1,place2,place3,player,leftarrow,rightarrow,shopText; //Buttons
    private Font font; //Writting style
    private int currency; //Money
    private int index = 0; //Index of the first item displayed in purchasable items

    //Icons for buttons
    private ImageIcon chosenPlayerImage = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Image/Joueur1.png");
    private ImageIcon previous = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/previous.png");
    private ImageIcon next = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/next.png");
    private Purchasable[] products = Purchasable.values(); //List of items that we can buy
    private int[] availableList = new int[products.length+6]; //ShopData infos
    int choosingPlayer = 0; //Player currently using the shop

    //Texts showed under items
    private String textPlace1name = products[index].getName(); //Name of the first item displayed
    private String textPlace11 = (availableList[index+6]==0)?products[index].getPrice()+"$":((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur 1: équipé":"Joueur 1: disponible"); //Price or information if the first item is equiped for the first player
    private String textPlace12 = (availableList[index+6]==0)?"":((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur 2: équipe":"Joueur 2: disponible"); //Information if the first item is equiped for the second player or not
    private String textPlace2name = products[(index+1)% products.length].getName();//Name of the second item displayed
    private String textPlace21 = (availableList[(index+1)% products.length+6]==0)?products[(index+1)% products.length].getPrice()+"$":((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");//Price or information if the second item is equiped for the first player
    private String textPlace22 = (availableList[(index+1)% products.length+6]==0)?"":((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible"); //Information if the second item is equiped for the second player or not
    private String textPlace3name = products[(index+2)% products.length].getName();//Name of the third item displayed
    private String textPlace31 = (availableList[(index+2)% products.length+6]==0)?products[(index+2)% products.length].getPrice()+"$":((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");//Price or information if the third item is equiped for the first player
    private String textPlace32 = (availableList[(index+2)% products.length+6]==0)?"":((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible"); //Information if the third item is equiped for the second player or not

    public ShopMenu(int width, int height) {

        setLayout(null); //We place everything manually
        setPreferredSize(new Dimension(width, height)); //JFrame size
        setVisible(true); //Shows the menu

        ShopMenu shop = this; //Needed in the controller

        try{
            font = Font.createFont(Font.TRUETYPE_FONT, Thread.currentThread().getContextClassLoader().getResourceAsStream(Window.BASE+Window.TEXTUREPACK+"Fonts/upheavtt.ttf"));
            font = font.deriveFont(80.0f); //Changes the font
            Scanner scanData = new Scanner(new File(Window.BASE+"Data/ShopData")); //Opens the ShopData file
            int i = 0;
            while(scanData.hasNext()){ //Reads the information of the file
                availableList[i]=Integer.valueOf(scanData.nextLine().split(":")[1]);
                i++;
            }
            scanData.close();
            //Rewrites every text that has to be changed due to the new information
            textPlace1name = products[index].getName();
            textPlace11 = (availableList[index+6]==0)?products[index].getPrice()+"$":((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur 1: équipé":"Joueur 1: disponible");
            textPlace12 = (availableList[index+6]==0)?"":((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur 2: équipe":"Joueur 2: disponible");
            textPlace2name = products[(index+1)% products.length].getName();
            textPlace21 = (availableList[(index+1)% products.length+6]==0)?products[(index+1)% products.length].getPrice()+"$":((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");
            textPlace22 = (availableList[(index+1)% products.length+6]==0)?"":((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible");
            textPlace3name = products[(index+2)% products.length].getName();
            textPlace31 = (availableList[(index+2)% products.length+6]==0)?products[(index+2)% products.length].getPrice()+"$":((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");
            textPlace32 = (availableList[(index+2)% products.length+6]==0)?"":((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible");
        } catch (FileNotFoundException e){
            try{
                (new File(Window.BASE+"Data/ShopData")).createNewFile(); //If the file was not created yet , we create it with the basic information
                PrintWriter writerDataScore = new PrintWriter(Window.BASE+"Data/ShopData");
                writerDataScore.println("CURRENTKNIFE1:" + 14);
                writerDataScore.println("CURRENTKNIFE2:" + 14);
                writerDataScore.println("CURRENTPARTICLE1:" + 6);
                writerDataScore.println("CURRENTPARTICLE2:" + 6);
                writerDataScore.println("CURRENTCOLOR1:" + 10);
                writerDataScore.println("CURRENTCOLOR2:" + 10);
                for(Purchasable i : products){
                    if(i==Purchasable.DEFAULTKNIFE || i==Purchasable.REDCOLOR ||i==Purchasable.TRIGOPARTICLE){ //Items we got in the beginning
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


        try{ //Take the information about money from CurrencyData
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

        retour = new JLabel("Retour"); //"Retour" button
        retour.setFont(font.deriveFont(30.0f));
        retour.setVisible(true);
        retour.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                Sounds.stopModeSound(); //Stops the shopmenu music
                shop.setVisible(false);
                Window frame = (Window) SwingUtilities.getWindowAncestor(shop); //Changes the window to get back to the start menu
                frame.getContentPane().remove(shop); //Removes the panel from the window
                frame.add(new StartMenu(width, height)); //Gives a new panel
            }

            public void mouseEntered(MouseEvent e) {
                retour.setForeground(Color.GRAY);
            }

            public void mouseExited(MouseEvent e) {
                retour.setForeground(Color.BLACK);
            }
        });

        leftarrow = new JLabel(previous); //Button to the previous item
        leftarrow.setVisible(true);
        leftarrow.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                index=((index-1)+products.length)%products.length; //The index is substracted of 1 in a circular way
                //Rewrites everything needed
                textPlace1name = products[index].getName();
                textPlace11 = (availableList[index+6]==0)?products[index].getPrice()+"$":((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                textPlace12 = (availableList[index+6]==0)?"":((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur 2: équipe":"Joueur 2: disponible");
                textPlace2name = products[(index+1)% products.length].getName();
                textPlace21 = (availableList[(index+1)% products.length+6]==0)?products[(index+1)% products.length].getPrice()+"$":((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                textPlace22 = (availableList[(index+1)% products.length+6]==0)?"":((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible");
                textPlace3name = products[(index+2)% products.length].getName();
                textPlace31 = (availableList[(index+2)% products.length+6]==0)?products[(index+2)% products.length].getPrice()+"$":((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                textPlace32 = (availableList[(index+2)% products.length+6]==0)?"":((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible");
                repaint();
            }
        });

        place1 = new JLabel(new ImageIcon(products[index].getPurchasableImage().getSprite())); //First item
        place1.setVisible(true);
        place1.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int tmp = availableList[index+6];
                if(Economy.shopAction(index,currency,availableList,products,choosingPlayer)){ //Does the action needed
                    if(index<=2){availableList[2+choosingPlayer]=index+6;}else{ //Equips in the right place
                        if(index<=6){availableList[4+choosingPlayer]=index+6;}else{
                            availableList[choosingPlayer]=index+6;}}
                    if(tmp==0){currency -= products[index].getPrice();} //If it wasn't available before (we just bought it)
                    availableList[index+6]=1; //Set to available
                    //Rewrites everything needed
                    textPlace11 = (availableList[index+6]==0)?products[index].getPrice()+"$":((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                    textPlace12 = (availableList[index+6]==0)?"":((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur 2: équipe":"Joueur 2: disponible");
                    textPlace21 = (availableList[(index+1)% products.length+6]==0)?products[(index+1)% products.length].getPrice()+"$":((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                    textPlace22 = (availableList[(index+1)% products.length+6]==0)?"":((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible");
                    textPlace31 = (availableList[(index+2)% products.length+6]==0)?products[(index+2)% products.length].getPrice()+"$":((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                    textPlace32 = (availableList[(index+2)% products.length+6]==0)?"":((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible");
                    repaint();
                }else{
                    textPlace11 = "ARGENT MANQUANT"; //Error message
                    repaint();
                    new Timer().schedule(new TimerTask() {
                        public void run() {
                            textPlace11 = products[index].getPrice()+"$";
                            repaint();
                        }
                    }, 1000); //After one second , the error disappears
                }
                repaint();
            }
        });

        place2 = new JLabel(new ImageIcon(products[(index+1)%products.length].getPurchasableImage().getSprite())); //Second item
        place2.setVisible(true); //Same as place1
        place2.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int tmp = availableList[(index+1)%products.length+6];
                if(Economy.shopAction((index+1)%products.length,currency,availableList,products,choosingPlayer)){
                    if((index+1)%products.length<=2){availableList[2+choosingPlayer]=(index+1)%products.length+6;}else{
                        if((index+1)%products.length<=6){availableList[4+choosingPlayer]=(index+1)%products.length+6;}else{
                            availableList[choosingPlayer]=(index+1)%products.length+6;}}
                    if(tmp==0){currency -= products[(index+1)%products.length].getPrice();}
                    availableList[(index+1)%products.length+6]=1;
                    textPlace11 = (availableList[index+6]==0)?products[index].getPrice()+"$":((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                    textPlace12 = (availableList[index+6]==0)?"":((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur 2: équipe":"Joueur 2: disponible");
                    textPlace21 = (availableList[(index+1)% products.length+6]==0)?products[(index+1)% products.length].getPrice()+"$":((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                    textPlace22 = (availableList[(index+1)% products.length+6]==0)?"":((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible");
                    textPlace31 = (availableList[(index+2)% products.length+6]==0)?products[(index+2)% products.length].getPrice()+"$":((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                    textPlace32 = (availableList[(index+2)% products.length+6]==0)?"":((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible");
                    repaint();
                }else{
                    textPlace21 = "ARGENT MANQUANT";
                    repaint();
                    new Timer().schedule(new TimerTask() {
                        public void run() {
                            textPlace21 = products[(index+1)% products.length].getPrice()+"$";
                            repaint();
                        }
                    }, 1000);
                }
                repaint();
            }
        });

        place3 = new JLabel(new ImageIcon(products[(index+2)%products.length].getPurchasableImage().getSprite())); //Third item
        place3.setVisible(true); //Same as place1
        place3.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int tmp = availableList[(index+2)%products.length+6];
                if(Economy.shopAction((index+2)%products.length,currency,availableList,products,choosingPlayer)){
                    if((index+2)%products.length<=2){availableList[2+choosingPlayer]=(index+2)%products.length+6;}else{
                        if((index+2)%products.length<=6){availableList[4+choosingPlayer]=(index+2)%products.length+6;}else{
                            availableList[choosingPlayer]=(index+2)%products.length+6;}}
                    if(tmp==0){currency -= products[(index+2)%products.length].getPrice();}
                    availableList[(index+2)%products.length+6]=1;
                    textPlace11 = (availableList[index+6]==0)?products[index].getPrice()+"$":((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                    textPlace12 = (availableList[index+6]==0)?"":((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur 2: équipe":"Joueur 2: disponible");
                    textPlace21 = (availableList[(index+1)% products.length+6]==0)?products[(index+1)% products.length].getPrice()+"$":((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                    textPlace22 = (availableList[(index+1)% products.length+6]==0)?"":((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible");
                    textPlace31 = (availableList[(index+2)% products.length+6]==0)?products[(index+2)% products.length].getPrice()+"$":((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                    textPlace32 = (availableList[(index+2)% products.length+6]==0)?"":((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible");
                    repaint();
                }else{
                    textPlace31 = "ARGENT MANQUANT";
                    repaint();
                    new Timer().schedule(new TimerTask() {
                        public void run() {
                            textPlace31 = products[(index+2)% products.length].getPrice()+"$";
                            repaint();
                        }
                    }, 1000);
                }
                repaint();
            }
        });

        rightarrow = new JLabel(next); // next item button
        rightarrow.setVisible(true);
        rightarrow.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                index=(index+1)%products.length; //Increments the index of the list in a circular way
                //Rewrites everything needed
                textPlace1name = products[index].getName();
                textPlace11 = (availableList[index+6]==0)?products[index].getPrice()+"$":((availableList[0]==index+6||availableList[2]==index+6||availableList[4]==index+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                textPlace12 = (availableList[index+6]==0)?"":((availableList[1]==index+6||availableList[3]==index+6||availableList[5]==index+6)?"Joueur 2: équipe":"Joueur 2: disponible");
                textPlace2name = products[(index+1)% products.length].getName();
                textPlace21 = (availableList[(index+1)% products.length+6]==0)?products[(index+1)% products.length].getPrice()+"$":((availableList[0]==(index+1)% products.length+6||availableList[2]==(index+1)% products.length+6||availableList[4]==(index+1)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                textPlace22 = (availableList[(index+1)% products.length+6]==0)?"":((availableList[1]==(index+1)%products.length+6||availableList[3]==(index+1)% products.length+6||availableList[5]==(index+1)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible");
                textPlace3name = products[(index+2)% products.length].getName();
                textPlace31 = (availableList[(index+2)% products.length+6]==0)?products[(index+2)% products.length].getPrice()+"$":((availableList[0]==(index+2)% products.length+6||availableList[2]==(index+2)% products.length+6||availableList[4]==(index+2)% products.length+6)?"Joueur 1: équipé":"Joueur 1: disponible");
                textPlace32 = (availableList[(index+2)% products.length+6]==0)?"":((availableList[1]==(index+2)%products.length+6||availableList[3]==(index+2)% products.length+6||availableList[5]==(index+2)% products.length+6)?"Joueur 2: équipé":"Joueur 2: disponible");
                repaint();
            }
        });

        player = new JLabel(chosenPlayerImage); //Choosing player button
        player.setVisible(true);
        player.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                choosingPlayer= (choosingPlayer+1)%2; //Changes the player number (0 if player 1 , 1 if player 2)
                if(choosingPlayer%2==0){ //Changes the icon depending on the player choosing
                    chosenPlayerImage = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Image/Joueur1.png");
                }else{
                    chosenPlayerImage = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Image/Joueur2.png");
                }
                repaint();
            }
        });

        //Sets bounds for buttons
        retour.setBounds((int)(width/38.4), (int)(height/1.16), width/14, (int)(height/10.8));
        add(retour);

        place1.setBounds(5*width/42, (int)(height/3), 4*width/21, (int)(height/6));
        add(place1);

        place2.setBounds(17*width/42, (int)(height/3), 4*width/21, (int)(height/6));
        add(place2);

        place3.setBounds(29*width/42, (int)(height/3), 4*width/21, (int)(height/6));
        add(place3);

        player.setBounds(19*width/42, 3*(int)(height/4), width/10, height/30);
        add(player);

        leftarrow.setBounds(width/84, (int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(leftarrow);

        rightarrow.setBounds(17*width/21, (int)(height/3), 2*(int)(width/11), (int)(height/6));
        add(rightarrow);

        shopText = new JLabel("BOUTIQUE"); //Title of the menu on top of the screen
        shopText.setForeground(Color.WHITE);
        shopText.setBounds(3*width/8, (int)(height/30), (int)(width/3), height/12);
        shopText.setFont(font);
        add(shopText);
    }

    @Override
    /**
     * Repaints the screen
     */
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(LoadImage.defaultBackground.getSprite(), 0, 0, null); //Loads background
        drawShop(g);
        //Reloads the icons
        player.setIcon(chosenPlayerImage);
        place1.setIcon(new ImageIcon(products[index].getPurchasableImage().getSprite()));
        place2.setIcon(new ImageIcon(products[(index+1)%products.length].getPurchasableImage().getSprite()));
        place3.setIcon(new ImageIcon(products[(index+2)%products.length].getPurchasableImage().getSprite()));
    }

    /**
     *Rewrites everything
     * @param g
     */
    public void drawShop(Graphics g){
        g.setColor(Color.WHITE);
        g.setFont(font.deriveFont(30.0f));
        //Rewrites everything needed
        g.drawString("Vous avez : " + currency, 3*Board.tailleEcran.width/7, Board.tailleEcran.height/7);
        g.drawString(textPlace11, (int)Math.round(place1.getBounds().getLocation().getX()+place1.getWidth()/10), (int)Math.round(place1.getBounds().getLocation().getY() + 1.3*place1.getHeight()));
        g.drawString(textPlace12, (int)Math.round(place1.getBounds().getLocation().getX()+place1.getWidth()/10), (int)Math.round(place1.getBounds().getLocation().getY() + 1.6*place1.getHeight()));
        g.drawString(textPlace1name, (int)Math.round(place1.getBounds().getLocation().getX()+place1.getWidth()/10), (int)Math.round(place1.getBounds().getLocation().getY() + place1.getHeight()));
        g.drawString(textPlace21, (int)Math.round(place2.getBounds().getLocation().getX()+place2.getWidth()/10), (int)Math.round(place2.getBounds().getLocation().getY() + 1.3*place2.getHeight()));
        g.drawString(textPlace22, (int)Math.round(place2.getBounds().getLocation().getX()+place2.getWidth()/10), (int)Math.round(place2.getBounds().getLocation().getY() + 1.6*place2.getHeight()));
        g.drawString(textPlace2name, (int)Math.round(place2.getBounds().getLocation().getX()+place2.getWidth()/10), (int)Math.round(place2.getBounds().getLocation().getY() + place2.getHeight()));
        g.drawString(textPlace31, (int)Math.round(place3.getBounds().getLocation().getX()+place3.getWidth()/10), (int)Math.round(place3.getBounds().getLocation().getY() + 1.3*place3.getHeight()));
        g.drawString(textPlace32, (int)Math.round(place3.getBounds().getLocation().getX()+place3.getWidth()/10), (int)Math.round(place3.getBounds().getLocation().getY() + 1.6*place3.getHeight()));
        g.drawString(textPlace3name, (int)Math.round(place3.getBounds().getLocation().getX()+place3.getWidth()/10), (int)Math.round(place3.getBounds().getLocation().getY() + place3.getHeight()));
    }
}
