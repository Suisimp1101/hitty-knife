package src.model;

import java.awt.*;
import java.util.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;

import src.model.Entite.Target;
import src.model.Entite.Knife;
import src.view.*;
import src.view.Window;

public class GameState {
    private int level;
    private Players[] actualPlayers;
    private GameMode gameMode;
    private int maxScore;
    private static ListLevel listLevel;
    private static List<Target> ciblesActives;
    //private Stage[] stages;


    public GameMode getGameMode(){
        return gameMode;
    }

    public Players[] getPlayers(){
        return actualPlayers;
    }

    public List<Target> getCiblesActives() {
        return ciblesActives;
    }

    public int getMaxScore(){
        return maxScore;            //renvoie le Highscore du mode concerné
    }

    public int getTotalScore(){         //renvoie le score de(s) joueur(s) 
        int score = 0;
        for(Players p : actualPlayers){
            score += p.getScore();
        }
        return score;
    }

    public int getWinner(){         //renvoie le chiffre du gagnant du mode Versus
        if(this.actualPlayers[0].getScore()>this.actualPlayers[1].getScore()){
            return this.actualPlayers[0].getPlayerNumber()+1;
        }else if(this.actualPlayers[0].getScore()<this.actualPlayers[1].getScore()){
            return this.actualPlayers[1].getPlayerNumber()+1;
        }else{
            return -1;
        }
    }

    /**
     * Adds targets in game
     * @param c : an array of Targets to add in-game
     */
     
     public void addTargets(Target... c) {
        for (int i=0; i<c.length; i++){
            ciblesActives.add(c[i]);
        }
    }
    

    /**
     * Removes a target from the list
     * @param c : the destroyed target
     */
    
    public void removeTarget(Target c) {
        ciblesActives.remove(c);
    }

    public GameState (GameMode mode) {
        try {
            Scanner scanData = new Scanner(new File(Window.BASE+"Data/ScoreData"));
            for (GameMode g : GameMode.values()){
                if (g==mode){
                    maxScore = Integer.valueOf(scanData.nextLine().split(":")[1]); // récupération de la valeur max du mode de jeu actuel
                    break;
                } else {
                    scanData.nextLine();
                }
            }
            scanData.close();
        } catch (FileNotFoundException e){
            maxScore=0;
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
        gameMode = mode;
        listLevel = new ListLevel();
        actualPlayers = new Players[gameMode.getNbKnife()];
        for (int i=0; i<gameMode.getNbKnife(); i++){
            actualPlayers[i] = new Players(0, 0, mode.getLives());
        }

        int cut1 = 0;
        int cut2 = 0;
        int particle1 = 0;
        int particle2 = 0;
        int color1 = 0;
        int color2 = 0;
        try{
            Scanner scanData = new Scanner(new File(Window.BASE+"Data/ShopData"));
            cut1 = Integer.valueOf(scanData.nextLine().split(":")[1]);
            cut2 = Integer.valueOf(scanData.nextLine().split(":")[1]);
            particle1 = Integer.valueOf(scanData.nextLine().split(":")[1]);
            particle2 = Integer.valueOf(scanData.nextLine().split(":")[1]);
            color1 = Integer.valueOf(scanData.nextLine().split(":")[1]);
            color2 = Integer.valueOf(scanData.nextLine().split(":")[1]);
            scanData.close();
        } catch (Exception e){
            System.out.println(e.getMessage());
        }

        switch(mode) { // permet de définir les couteaux
            case SOLO :
                level = 0;
                Knife k = Knife.firstKnife.clone(mode.getOriginsVect()[0].clone(), 0, this);
                BetterColor c = new BetterColor(false, Color.RED);
                Particle p = new TrigonometricParticle(100, k.getPosition(), null);
                switch(cut1){
                    case 13 : {k = Knife.speedyKnife.clone(mode.getOriginsVect()[0].clone(), 0, this);break;}
                    default : {k = Knife.firstKnife.clone(mode.getOriginsVect()[0].clone(), 0, this);break;}
                }
                switch(color1){
                    case 9 : {c= new BetterColor(true, null);break;}
                    case 11 : {c= new BetterColor(false, new Color(66, 81, 245));break;}
                    case 12 : {c= new BetterColor(false, new Color(66, 245, 129));break;}
                    default : {c = new BetterColor(false, new Color(245, 66, 66));break;}
                }
                switch(particle1){
                    case 7 : {p = new RoundParticle(100, k.getPosition(), null);break;}
                    case 8 : {p = new RandomParticle(100, k.getPosition(), null);break;}
                    default : {p = new TrigonometricParticle(100, k.getPosition(),null);break;}
                }
                actualPlayers[0].setKnife(k);
                actualPlayers[0].setParticle(p);
                actualPlayers[0].setColor(c);
                break;

            case COOP :
                listLevel.clearTarget();
                Knife k1 = Knife.firstKnife.clone(mode.getOriginsVect()[0].clone(), 0, this);
                Knife k2 = Knife.firstKnife.clone(mode.getOriginsVect()[1].clone(), 1, this);
                BetterColor c1 = new BetterColor(false, Color.RED);
                BetterColor c2 = new BetterColor(false, Color.RED);
                Particle p1 = new TrigonometricParticle(100, k1.getPosition(),null);
                Particle p2 = new TrigonometricParticle(100, k2.getPosition(),null);
                switch(cut1){
                    case 13 : {k1 = Knife.speedyKnife.clone(mode.getOriginsVect()[0].clone(), 0, this);break;}
                    default : {k1 = Knife.firstKnife.clone(mode.getOriginsVect()[0].clone(), 0, this);break;}
                }
                switch(color1){
                    case 9 : {c1= new BetterColor(true, null);break;}
                    case 11 : {c1= new BetterColor(false, Color.BLUE);break;}
                    case 12 : {c1= new BetterColor(false, Color.GREEN);break;}
                    default : {c1 = new BetterColor(false, Color.RED);break;}
                }
                switch(particle1){
                    case 7 : {p1 = new RoundParticle(100, k1.getPosition(), null);break;}
                    case 8 : {p1 = new RandomParticle(100, k1.getPosition(), null);break;}
                    default : {p1 = new TrigonometricParticle(100, k1.getPosition(),null);break;}
                }
                switch(cut2){
                    case 13 : {k2 = Knife.speedyKnife.clone(mode.getOriginsVect()[1].clone(), 1, this);break;}
                    default : {k2 = Knife.firstKnife.clone(mode.getOriginsVect()[1].clone(), 1, this);break;}
                }
                switch(color2){
                    case 9 : {c2= new BetterColor(true, null);break;}
                    case 11 : {c2= new BetterColor(false, Color.BLUE);break;}
                    case 12 : {c2= new BetterColor(false, Color.GREEN);break;}
                    default : {c2 = new BetterColor(false, Color.RED);break;}
                }
                switch(particle2){
                    case 7 : {p2 = new RoundParticle(100, k2.getPosition(), null);break;}
                    case 8 : {p2 = new RandomParticle(100, k2.getPosition(), null);break;}
                    default : {p2 = new TrigonometricParticle(100, k2.getPosition(),null);break;}
                }

                actualPlayers[0].setKnife(k1);
                actualPlayers[1].setKnife(k2);
                actualPlayers[0].setParticle(p1);
                actualPlayers[1].setParticle(p2);
                actualPlayers[0].setColor(c1);
                actualPlayers[1].setColor(c2);
                break;

            case VERSUS :
                listLevel.clearTarget();
                Knife k1bis = Knife.firstKnife.clone(mode.getOriginsVect()[0].clone(), 0, this);
                Knife k2bis = Knife.firstKnife.clone(mode.getOriginsVect()[1].clone(), 1, this);
                BetterColor c1bis = new BetterColor(false, Color.RED);
                BetterColor c2bis = new BetterColor(false, Color.RED);
                Particle p1bis = new TrigonometricParticle(100, k1bis.getPosition(),null);
                Particle p2bis = new TrigonometricParticle(100, k2bis.getPosition(),null);
                switch(cut1){
                    case 13 : {k1bis = Knife.speedyKnife.clone(mode.getOriginsVect()[0].clone(), 0, this);break;}
                    default : {k1bis = Knife.firstKnife.clone(mode.getOriginsVect()[0].clone(), 0, this);break;}
                }
                switch(color1){
                    case 9 : {c1bis= new BetterColor(true, null);break;}
                    case 11 : {c1bis= new BetterColor(false, Color.BLUE);break;}
                    case 12 : {c1bis= new BetterColor(false, Color.GREEN);break;}
                    default : {c1bis= new BetterColor(false, Color.RED);break;}
                }
                switch(particle1){
                    case 7 : {p1bis = new RoundParticle(100, k1bis.getPosition(), null);break;}
                    case 8 : {p1bis = new RandomParticle(100, k1bis.getPosition(), null);break;}
                    default : {p1bis = new TrigonometricParticle(100, k1bis.getPosition(),null);break;}
                }
                switch(cut2){
                    case 13 : {k2bis = Knife.speedyKnife.clone(mode.getOriginsVect()[1].clone(), 1, this);break;}
                    default : {k2bis = Knife.firstKnife.clone(mode.getOriginsVect()[1].clone(), 1, this);break;}
                }
                switch(color2){
                    case 9 : {c2bis= new BetterColor(true, null);break;}
                    case 11 : {c2bis= new BetterColor(false, Color.BLUE);break;}
                    case 12 : {c2bis= new BetterColor(false, Color.GREEN);break;}
                    default : {c2bis = new BetterColor(false, Color.RED);break;}
                }
                switch(particle2){
                    case 7 : {p2bis = new RoundParticle(100, k2bis.getPosition(), null);break;}
                    case 8 : {p2bis = new RandomParticle(100, k2bis.getPosition(), null);break;}
                    default : {p2bis = new TrigonometricParticle(100, k2bis.getPosition(),null);break;}
                }

                actualPlayers[0].setKnife(k1bis);
                actualPlayers[1].setKnife(k2bis);
                actualPlayers[0].setParticle(p1bis);
                actualPlayers[1].setParticle(p2bis);
                actualPlayers[0].setColor(c1bis);
                actualPlayers[1].setColor(c2bis);
                Target.initialiseGoldenTarget(this);
                break;

            case FOLLOWMODE :
                /*
                 * J'attribue une valeur de OriginVect arbitraire pour le mode follow, il sera changé plus tard en fonction de la classe GameMode
                */
                listLevel.clearTarget();
                Straight temporaryOriginStraight = new Straight(new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getHeight()), new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getWidth()));
                Knife kbis = Knife.speedyKnife.clone(temporaryOriginStraight, 0, this);
                BetterColor cbis = new BetterColor(false, Color.RED);
                Particle pbis = new TrigonometricParticle(100, kbis.getPosition(),null);
                switch(cut1){
                    case 13 : {kbis = Knife.speedyKnife.clone(temporaryOriginStraight, 0, this);break;}
                    default : {kbis = Knife.firstKnife.clone(temporaryOriginStraight, 0, this);break;}
                }
                switch(color1){
                    case 9 : {cbis= new BetterColor(true, null);break;}
                    case 11 : {cbis= new BetterColor(false, Color.BLUE);break;}
                    case 12 : {cbis= new BetterColor(false, Color.GREEN);break;}
                    default : {cbis = new BetterColor(false, Color.RED);break;}
                }
                switch(particle1){
                    case 7 : {pbis = new RoundParticle(100, kbis.getPosition(), null);break;}
                    case 8 : {pbis = new RandomParticle(100, kbis.getPosition(), null);break;}
                    default : {pbis = new TrigonometricParticle(100, kbis.getPosition(),null);break;}
                }
                actualPlayers[0].setKnife(kbis);
                actualPlayers[0].setParticle(pbis);
                actualPlayers[0].setColor(cbis);
                kbis.stopRotation();
                break;
        }
        ciblesActives = new ArrayList<Target>();
        for (Target t : listLevel.getTargets()){
            t.setGameState(this);
            ciblesActives.add(t.clone());
        }

    }

    /**
     * Fonction update(), qui met à jour le model du jeu, elle sera appelée dans le timer de rafraichissement
     * doit : 
     *  -mettre en place les déplacements (appeler les fonctions de déplacements sur tout les objets)
     *  -
     */ 
    public void update() {
        for(int i = 0; i < actualPlayers.length; i++) {
            //déplace les couteaux (mise à jour des coord)
            actualPlayers[i].getKnife().moveRotation();
            actualPlayers[i].getKnife().move();
            for(int j = 0; j < ciblesActives.size(); j++) {
                //vérifie les collisions couteau/cible
                if(actualPlayers[i].getKnife().collision(ciblesActives.get(j)) && !(ciblesActives.get(j).getTouched())){
                    CollisionCouteauCible(actualPlayers[i] , ciblesActives.get(j));
                    ciblesActives.get(j).targetCollision();
                    j--;
                    actualPlayers[i].getKnife().knifeCollision();
                }
            }
            for(int j = 0; j < actualPlayers.length; j++) {
                //vérifie les collisions couteau/couteau
                if(actualPlayers[i].getKnife().collision( actualPlayers[j].getKnife())){
                    if(i!=j){
                        actualPlayers[i].getKnife().knifeCollision();
                        actualPlayers[j].getKnife().knifeCollision();
                    }
                }
            }
        }

        for(int i = 0; i < ciblesActives.size(); i++) {
            //déplace les cibles
            ciblesActives.get(i).move();
        }
        newTargets();
    }
    

    /*
     * function allowing only a small part of the game to be updated (used for the slow motion effect when destroying a target)
     */
    public void partielUpdate(){
        for (Players p : actualPlayers){
            p.getKnife().moveRotation();
        }
    }

    /**
     * @return a random value between min and (max-1)
     */
    public static int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min)) + min);
    }

    /**
     * Function that determines what type of target should be added in-game (for coop and versus modes)
     * @return integer value between -1 and 1, which corresponds with a type of target
     * -1 : golden target
     * 0 : red target (player one's targets)
     * 1 : blue target (player two's targets)
     */
    public int selectTargetTwoPlayer() {
        int player1 = 0;
        int player2 = 0;
        for(Target t : getCiblesActives()) {
            if(t.getPlayerNumber() == 0) {
                player1++;
            } else if(t.getPlayerNumber() == 1){
                player2++;
            }
        }
        if (player1 > player2 || getCiblesActives().isEmpty() || (player1 == player2 && player1 == 0)) {
            return 1;
        } if (player1 < player2) {
            return 0;
        } else {
            return -1;
        }
    }

    public static Straight randomStraight(int x1, int x2 , int y1, int y2){
        int x = getRandomNumber(x1,x2);
        int y = getRandomNumber(y1,y2);
        int xbis = getRandomNumber(x1,x2);
        int ybis = getRandomNumber(y1,y2);
        while(Math.sqrt(Math.pow((x-xbis),2)+Math.pow((y-ybis),2))<100){
            x = getRandomNumber(x1,x2);
            y = getRandomNumber(y1,y2);
            xbis = getRandomNumber(x1,x2);
            ybis = getRandomNumber(y1,y2);
        }
        Coord pos1 = new Coord(x,y);
        Coord pos2 = new Coord(xbis,ybis);
        return(new Straight(pos1.clone(), pos2.clone()));
    }

    public void spawnTarget(int x1 , int x2 , int y1 , int y2){
        Target newTarget;
        switch(getGameMode()) {
            case VERSUS :
                newTarget = Target.initialiseTarget(selectTargetTwoPlayer(), randomStraight(x1,x2,y1,y2));
                newTarget.setGameState(this);
                addTargets(newTarget);
                break;

            case SOLO :
                newTarget = Target.initialiseTarget(0, randomStraight(x1,x2,y1,y2));
                newTarget.setGameState(this);
                addTargets(newTarget);
                break;

            case COOP :
                newTarget = Target.initialiseTarget(-1, randomStraight(x1,x2,y1,y2));
                newTarget.setGameState(this);
                addTargets(newTarget);
                break;
            
            case FOLLOWMODE :
                int x = getRandomNumber((int)(Board.tailleEcran.getWidth()/19.2),(int)(Board.tailleEcran.getWidth()/1.05));
                int y = getRandomNumber(0, (int)(Board.tailleEcran.getHeight()/8));
                Coord pos1 = new Coord(x,y);
                newTarget = Target.initialiseTarget(0, new Straight(pos1.clone(), new Coord(x, (int)Board.tailleEcran.getHeight() + 100)));
                newTarget.setGameState(this);
                newTarget.setDeplacementSpeed(1);
                addTargets(newTarget);
                break;
        }
    }

    public void newTargets(){
        double w = Board.tailleEcran.getWidth();
        double h = Board.tailleEcran.getHeight();
        switch(getGameMode()){
            case SOLO :
                if (ciblesActives.isEmpty()){
                    listLevel.nextLevel();
                    for (Target t : listLevel.getTargets()){
                        t.setGameState(this);
                        ciblesActives.add(t.clone());
                    }
                }
                break;

            case COOP :
                if(getCiblesActives().size()<1){
                    spawnTarget((int)(w/19.2),(int) (w/1.05),(int)(h/21.6), (int)(h/3));
                }
                break;

            case VERSUS :
                if(getCiblesActives().size()<3){
                    switch(selectTargetTwoPlayer()){
                        case 0 : spawnTarget((int)(w/19.2),(int)(w/3.56),(int)(h/21.6), (int) (h/3));break;
                        case 1 : spawnTarget((2*(int) w/3),(int)(w/1.07),(int)(h/21.6), (int)(h/3));break;
                        case -1 : break;
                    }
                }
                break;

            case FOLLOWMODE:
                if(getCiblesActives().size() < 5) {
                    spawnTarget(100,(int) Board.tailleEcran.getWidth() - 100, 50, (int) Board.tailleEcran.getHeight()/2-900);
                }
                break;
        }
    }

    public void CollisionCouteauCible(Players p , Target t) {
        switch (getGameMode()) {
            case SOLO:
                p.incrementCombo(1);
                p.incrementScore(p.getCombo()>3 ? 2+p.getCombo()*2 : p.getCombo());
                break;
            case VERSUS:
                if (p.getPlayerNumber() == t.getPlayerNumber()){
                    p.incrementCombo(1);
                    p.incrementScore(p.getCombo()>3 ? 2+p.getCombo()*2 : p.getCombo());
                } else if (t.getPlayerNumber() == -1){
                    p.incrementCombo(1);
                    p.incrementScore(p.getCombo()*4);
                } else {
                    p.setCombo(0);
                    p.incrementScore(-2);
                }
                break;
            case COOP :
                p.incrementCombo(1);
                p.incrementScore(p.getCombo()*4);               
                break;

            case FOLLOWMODE:
                p.incrementCombo(1);
                p.incrementScore(p.getCombo());
                break;
        }
        if (getGameMode() != GameMode.FOLLOWMODE) {
            p.incrementCurrency(p.getCombo()>3 ? 2+p.getCombo()*2 : p.getCombo());
        }
        updateCurrency(p.getCurrency()); 
    }
    

    /**
     * @return true and sets the max score of player's if a player has no more lives.
     */
    public boolean getFinished(){
        for (Players p:actualPlayers){
            if (p.getLives()>0){
                return false;
            }
        }
        if (gameMode != GameMode.COOP) {
            for (Players p:actualPlayers){
                if (p.getScore() > maxScore){
                    try {
                        Scanner scanData = new Scanner(new File(Window.BASE+"Data/ScoreData"));
                        int[] tabScoreMax = {Integer.valueOf(scanData.nextLine().split(":")[1]), Integer.valueOf(scanData.nextLine().split(":")[1]), Integer.valueOf(scanData.nextLine().split(":")[1]), Integer.valueOf(scanData.nextLine().split(":")[1])};
                        scanData.close();
                        PrintWriter writerDataScore = new PrintWriter(Window.BASE+"Data/ScoreData");
                        for (int i = 0; i<tabScoreMax.length; i++){
                            if (GameMode.values()[i]==gameMode){
                                writerDataScore.println(gameMode+":"+p.getScore());
                            } else {
                                writerDataScore.println(GameMode.values()[i] + ":" + tabScoreMax[i]);
                            }
                        }
                        writerDataScore.close();
                        maxScore = p.getScore();
                    } catch (NoSuchElementException|FileNotFoundException e){
                        try{
                            (new File(Window.BASE+"Data/ScoreData")).createNewFile();
                            PrintWriter writerDataScore = new PrintWriter(Window.BASE+"Data/ScoreData");
                            for (GameMode g:GameMode.values()){
                                if (g==gameMode){
                                    writerDataScore.println(gameMode+":"+p.getScore());
                                } else {
                                    writerDataScore.println(g + ":" + 0);
                                }
                            }
                            writerDataScore.close();
                        } catch (Exception error){
                            System.out.println(e.getMessage());
                        } 
                    } catch (Exception e){
                        System.out.println(e.getMessage());
                        System.out.println("fichier de sauvegarde non trouvé");
                    }
                }
            }
        } else {
            int n = 0;
            for(Players p : actualPlayers) {
                n += p.getScore();
            }
            if (n > maxScore) {
                try {
                    Scanner scanData = new Scanner(new File(Window.BASE+"Data/ScoreData"));
                    int[] tabScoreMax = {Integer.valueOf(scanData.nextLine().split(":")[1]), Integer.valueOf(scanData.nextLine().split(":")[1]), Integer.valueOf(scanData.nextLine().split(":")[1]), Integer.valueOf(scanData.nextLine().split(":")[1])};
                    scanData.close();
                    PrintWriter writerDataScore = new PrintWriter(Window.BASE+"Data/ScoreData");
                    for (int i = 0; i<tabScoreMax.length; i++){
                        if (GameMode.values()[i]==gameMode){
                            writerDataScore.println(gameMode+":"+n);
                        } else {
                            writerDataScore.println(GameMode.values()[i] + ":" + tabScoreMax[i]);
                        }
                    }
                    writerDataScore.close();
                    maxScore = n;
                } catch (NoSuchElementException|FileNotFoundException e){
                    try{
                        (new File(Window.BASE+"Data/ScoreData")).createNewFile();
                        PrintWriter writerDataScore = new PrintWriter(Window.BASE+"Data/ScoreData");
                        for (GameMode g:GameMode.values()){
                            if (g==gameMode){
                                writerDataScore.println(gameMode+":"+n);
                            } else {
                                writerDataScore.println(g + ":" + 0);
                            }
                        }
                        writerDataScore.close();
                    } catch (Exception error){
                        System.out.println(e.getMessage());
                    } 
                } catch (Exception e){
                    System.out.println(e.getMessage());
                    System.out.println("fichier de sauvegarde non trouvé");
                }
            }
        }
        return true;
    }

    public static void updateCurrency(int currency) {
        try {

            BufferedReader reader = new BufferedReader(new FileReader(Window.BASE + "Data/CurrencyData"));
            String line = reader.readLine();
            reader.close();

            int currentCurrency = 0;
            if (line != null) {
                String[] parts = line.split(":");
                if (parts.length == 2 && parts[0].equals("CURRENCY")) {
                    currentCurrency = Integer.parseInt(parts[1]);
                }
            }

            int updatedCurrency = currentCurrency + currency;

            PrintWriter writer = new PrintWriter(new FileWriter(Window.BASE + "Data/CurrencyData"));
            writer.println("CURRENCY:" + updatedCurrency);
            writer.close();
            
        } catch (NoSuchElementException|FileNotFoundException e) {
            try{
                (new File(Window.BASE+"Data/CurrencyData")).createNewFile();
                PrintWriter writerDataScore = new PrintWriter(Window.BASE+"Data/CurrencyData");
                writerDataScore.println("CURRENCY:" + currency);
                writerDataScore.close();
            } catch (Exception error){
                System.out.println(e.getMessage());
            } 
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("fichier de sauvegarde non trouvé");
        }
    }
    

}
