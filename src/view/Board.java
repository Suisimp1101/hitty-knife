package src.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import java.util.Timer;
import java.util.TimerTask;

import src.model.Players;
import src.controller.FollowModeController;
import src.controller.SoloController;
import src.controller.TwoPlayerController;
import src.model.GameState;
import src.model.ListLevel;
import src.model.Coord;
import src.model.GameMode;
import src.model.Entite.Knife;
import src.model.Entite.Target;

/**
 * class extending JPanel which shows the game and refreshes the game
 */
public class Board extends JPanel{
    GameState game;
    public static Dimension tailleEcran = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
    Font font;
    KeyListener controller;
    MouseListener mouseController;
    boolean threadAlive = false;
    public static Target toDestroy;
    private int frameRate = 7;
    int countdownFrameRate = 0;
    boolean slow = false;
    boolean stopped = false;
    Image animation = Toolkit.getDefaultToolkit().createImage(Window.BASE+Window.TEXTUREPACK+"Image/TargetDestroyed.gif");
    private boolean paused = false;
    private PauseMenu pauseMenu;
    private ListParticle particle; 

    private KeyListener keyListener = new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                togglePause();
            }
        }
    };

    public Board(GameMode mode){
        try{
            font = Font.createFont(Font.TRUETYPE_FONT, Thread.currentThread().getContextClassLoader().getResourceAsStream(Window.BASE+Window.TEXTUREPACK+"Fonts/upheavtt.ttf"));
            font = font.deriveFont(30.0f);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
        switch(mode) {
            case SOLO :
                game = new GameState(mode);
                controller = new SoloController(game);
                this.addKeyListener(controller);
                this.setFocusable(true); // Ensure the board is focusable
                this.requestFocusInWindow(); // Request focus for the board to receive key events
                this.update();
                break;

            case COOP :
                game = new GameState(mode);
                this.update();
                controller = new TwoPlayerController(game);
                this.addKeyListener(controller);
                this.setFocusable(true); // Ensure the board is focusable
                this.requestFocusInWindow(); // Request focus for the board to receive key events
                break;

            case VERSUS :
                game = new GameState(mode);
                this.update();
                controller = new TwoPlayerController(game);
                this.addKeyListener(controller);
                this.setFocusable(true); // Ensure the board is focusable
                this.requestFocusInWindow(); // Request focus for the board to receive key events
                break;

            case FOLLOWMODE :
                game = new GameState(mode);
                this.update();
                mouseController = new FollowModeController(game);
                this.addMouseListener(mouseController);
                this.addMouseMotionListener((MouseMotionListener) mouseController);
                this.setFocusable(true); // Ensure the board is focusable
                this.requestFocusInWindow(); // Request focus for the board to receive key events
                break;
        }

        particle = new ListParticle(50);
        pauseMenu = new PauseMenu(this);
        pauseMenu.setVisible(false);
        addKeyListener(keyListener);
        add(pauseMenu);

    }
    /**
     * function which constantly updates the game
     */
    public void update() {
        new Timer().schedule(new TimerTask() {
          public void run() {
            countdownFrameRate++;
            if (!stopped && ((slow && countdownFrameRate % 3 == 0) || !slow || game.getGameMode() == GameMode.FOLLOWMODE)){
                repaint();
                game.update();
                if(game.getFinished()){
                    endgame();
                    this.cancel();
                }
            } else if (!stopped && ((slow && countdownFrameRate % 2 == 0) || !slow)){
                repaint();
                game.partielUpdate();
            }
          }
        }, 0, frameRate);
    }

    /**
     * function which toggle the pause if the pause button (escape) is pressed
     */
    private void togglePause() {
        if (paused) {
            resumeGame();
        } else {
            pauseGame();
        }
    }

    /**
     *function which pauses the game 
     */
    private void pauseGame() {
        Sounds.playPauseSound();
        paused = true;
        pauseMenu.setVisible(true);
        stopped = true;
        repaint();
    }

    /**
     * function which pauses the game
     */
    void resumeGame() {
        paused = false;
        pauseMenu.setVisible(false);
        stopped = false;
        repaint();
    }
    
    /**
     * function which creates a new main menu and send back the user to it
     */
    void backToMenu() {
        switch(this.game.getGameMode()){
            case SOLO:
                Sounds.stopLevelOneSound();
                break;

            case COOP:
                Sounds.stopTwoPlayersSound();
                break;
            
            case VERSUS:
                Sounds.stopTwoPlayersSound();
                break;
            
            case FOLLOWMODE:
                Sounds.stopLevelOneSound();
                break;
        }
        Window frame = (Window) SwingUtilities.windowForComponent(this);
        frame.getContentPane().remove(this);
        StartMenu startMenu = new StartMenu(frame.getWidth(), frame.getHeight());
        frame.add(startMenu);
        startMenu.requestFocusInWindow();
        frame.validate();
    }

    /**
     * function which closes the game
     */
    public void exitGame() {
        System.exit(0);
    }

    /**
     *function which ends the game and creates an EndMenu according to the played game mode 
     */
    public void endgame(){
        this.setVisible(false);
        Window frame = (Window) SwingUtilities.windowForComponent(this);
        frame.getContentPane().remove(this);
        switch(this.game.getGameMode()){
            case SOLO:
                Sounds.stopLevelOneSound();
                EndMenuSolo end = new EndMenuSolo((int) tailleEcran.getWidth(), (int) tailleEcran.getHeight(), this.game);              
                frame.add(end);
                end.requestFocusInWindow();
                end.setVisible(true);
                frame.validate();
                break;

            case COOP:
                Sounds.stopTwoPlayersSound();
                EndMenuCoop endCoop = new EndMenuCoop((int) tailleEcran.getWidth(), (int) tailleEcran.getHeight(), this.game);          
                frame.add(endCoop);
                endCoop.requestFocusInWindow();
                endCoop.setVisible(true);
                frame.validate();
                break;
            
            case VERSUS:
                Sounds.stopTwoPlayersSound();
                EndMenuVs endVs = new EndMenuVs((int) tailleEcran.getWidth(), (int) tailleEcran.getHeight(), this.game, this.game.getWinner());     
                frame.add(endVs);
                endVs.requestFocusInWindow();
                endVs.setVisible(true);
                frame.validate();
                break;
            
            case FOLLOWMODE:
                Sounds.stopLevelOneSound();
                EndMenuFollow endFollow = new EndMenuFollow((int) tailleEcran.getWidth(), (int) tailleEcran.getHeight(), this.game);    
                frame.add(endFollow);
                endFollow.requestFocusInWindow();
                endFollow.setVisible(true);
                frame.validate();
                break;
        }
        
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        ((Graphics2D)g).fill(getBounds());
        g.drawImage(LoadImage.background1.getSprite(), 0, 0, null);
        drawTargets(g);
        drawCut(g);
        HUD(g);
        animationDestruction(g);
        drawControls(g);
        //drawTest(g);
        //g.drawOval(AncestorEntity.debugPoint.getX()-10, AncestorEntity.debugPoint.getY()-10, 20, 20); //debug Bezier

        if (paused) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setColor(new Color(0, 0, 0, 128)); // Semi-transparent black
            g2d.fillRect(0, 0, getWidth(), getHeight());
            g2d.dispose();
        }        
    }


    /**
     *function which draws the knives 
     */
    public void drawCut(Graphics g){
        for(int i = 0; i < game.getPlayers().length; i++) {
            Players p = game.getPlayers()[i];
            Knife c = p.getKnife();
            g.setColor(Color.BLACK);
            //((Graphics2D)g).draw(c.getHitbox().getContenu());
            g.drawImage(LoadImage.rotate(c.getImgChar().getSprite(), c.getAngle()), c.getPosition().getX(), c.getPosition().getY(), null);
            drawParticle(g, c);
            g.setColor(Color.RED);
            //((Graphics2D)g).drawLine(c.getVect().getOrigine().getX(), c.getVect().getOrigine().getY(), c.getVect().getArrive().getX(), c.getVect().getArrive().getY());
            //((Graphics2D)g).fillOval(c.getVect().getArrive().getX(), c.getVect().getArrive().getY(), 10, 10);
        }
    }

    /**
     * function which draws the particles following the knife
     * @param k : the knife which the particles are related to
     */
    public void drawParticle(Graphics g, Knife k){
        int cos = (int)Math.round(Math.cos(Math.toRadians(k.getAngle()))*60);
        int sin = (int)Math.round(Math.sin(Math.toRadians(k.getAngle()))*60);
        int x = k.getPosition().getX() + k.getImgChar().getSprite().getWidth()/2;
        int y = k.getPosition().getY() + k.getImgChar().getSprite().getHeight()/2;
        Coord coordParticle = new Coord(x-cos, y-sin);
        if (!k.isRotating()){
            particle.addParticle(coordParticle, k.getOwner());
            particle.draw(g);
        } else {
            particle.update();
        }
        
    }

    public void drawTest(Graphics g){
        int y = 50;
        for (int i=0; i<ListLevel.testInitX.size(); i++){
            y+=20;
            g.drawLine(ListLevel.testInitX.get(i), 0, ListLevel.testInitX.get(i), 10000);
            g.drawString(""+i, ListLevel.testInitX.get(i), y);
            g.setColor(Color.red);
            g.drawLine(ListLevel.testEndX.get(i), 0, ListLevel.testEndX.get(i),10000);
            g.drawString(""+i, ListLevel.testEndX.get(i), y);
            g.setColor(Color.black);
        }
    }

    /**
     *function which draws the destroyed animation for the targets when they are destroyed
     */
    public void animationDestruction(Graphics g){
        if (toDestroy != null){
            g.drawImage(animation, toDestroy.getPosition().getX(), toDestroy.getPosition().getY(), null);
            slow = true;
            if (!threadAlive){
                threadAlive = true;
                new Thread(){
                    public void run(){
                        try{
                            sleep(400);
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        } 
                        toDestroy = null;
                        threadAlive = false;
                        try{sleep(1000);} catch (Exception e){System.out.println(e.getMessage());}
                        slow = false;
                    }
                }.start();
            }
        }
    }

    /**
     * function which draws the targets
     */
    public void drawTargets(Graphics g) {
        for(int i = 0; i < game.getCiblesActives().size(); i++){
            Target c = game.getCiblesActives().get(i);
            //((Graphics2D)g).draw(c.getHitbox().getContenu());

            g.drawImage(c.getImgChar().getSprite(), c.getPosition().getX(), c.getPosition().getY(), null);

            
            g.setColor(Color.RED);
            //((Graphics2D)g).drawLine(c.getVect().getOrigine().getX(), c.getVect().getOrigine().getY(), c.getVect().getArrive().getX(), c.getVect().getArrive().getY());
            //((Graphics2D)g).fillOval(c.getVect().getArrive().getX(), c.getVect().getArrive().getY(), 10, 10);
        }
    }

    /**
     *function which draws the players' scores, combos at their respective coordinates and the targets' lives above them
     */
    public void HUD(Graphics g) {
        int xCut;
        int yLives = (int)(tailleEcran.height/1.07);
        int yScore = tailleEcran.height/36;
        int yCombo = (int)(tailleEcran.height/21.6);
        for (int i=0; i<game.getPlayers().length; i++){
            // draw life (number of knife)
            xCut = game.getGameMode().getOriginsVect()[i].getOrigine().getX();
            for (int j=0; j<game.getPlayers()[i].getLives(); j++){
                g.drawImage(LoadImage.lifeKnife.getSprite(), xCut, yLives, null);
                xCut+=LoadImage.imgHeart.getSprite().getWidth();
            }
            xCut = game.getGameMode().getOriginsVect()[i].getOrigine().getX();


            // draw score
            g.setColor(Color.BLACK);
            g.setFont(font);
            String score = "Score : "+ game.getPlayers()[i].getScore();
            g.drawString(score, xCut, yScore);


            // draw combo
            String combo = "Combo : "+game.getPlayers()[i].getCombo();
            g.drawString(combo, xCut, yCombo);

        }



        // draw life of target
        for (int i=0; i<game.getCiblesActives().size(); i++){
            int xTarget = game.getCiblesActives().get(i).getPosition().getX() + (game.getCiblesActives().get(i).getImgChar().getSprite().getWidth()/2 - LoadImage.imgHeart.getSprite().getWidth()*game.getCiblesActives().get(i).getPv()/2);
            int yTarget = game.getCiblesActives().get(i).getPosition().getY() - LoadImage.imgHeart.getSprite().getHeight() ;
            for (int j=0; j<game.getCiblesActives().get(i).getPv(); j++){
                g.drawImage(LoadImage.imgHeart.getSprite(), xTarget, yTarget, null);
                xTarget+=LoadImage.imgHeart.getSprite().getWidth();
            }
        }
    }

    /**
     *function which draws the game controls for the players 
     */
    public void drawControls(Graphics g){
        g.setFont(font.deriveFont(30.0f));
        switch(game.getGameMode()){
            case SOLO :

                g.setColor(Color.BLACK);
                g.drawString("SPACE : throw knife", 25, 350);
                g.drawString("esc : pause", 25, 375);
                break;
            
            case COOP: 

                g.setColor(new Color(0,0,139));;
                g.drawString("A : throw player 1 knife", 25, 350);
                g.setColor(new Color(139,0,0));
                g.drawString("P : throw player 2 knife", 25, 375);
                g.setColor(Color.BLACK);
                g.drawString("esc : pause", 25, 400);
                break;

            case VERSUS:

                g.setColor(new Color(0,0,139));
                g.drawString("A : throw player 1 knife", 25, 350);
                g.setColor(new Color(139,0,0));
                g.drawString("P : throw player 2 knife", 25, 375);
                g.setColor(Color.BLACK);
                g.drawString("esc : pause", 25, 400);
                break;

            case FOLLOWMODE:

                g.setColor(Color.BLACK);
                g.drawString("Left click : throw knife", 25, 350);
                g.drawString("esc : pause", 25, 375);
                break;
        }
        
    }

}


