package src.view;

import java.io.File;
import java.io.IOException;
import javax.sound.sampled.*;

public class Sounds {
    private static Clip Start, Mode, LevelOne, TwoPlayers, Selected, KnifeThrow, KnifeThrow2, TargetHit, TargetDestroyed, Pause;
    private Sounds() {}

    public static final Sounds SOUND = new Sounds();


    public static void playStartSound(){
        {
            try {
                File file = new File("src/ressources/Sounds/Title.wav");
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
                Start = AudioSystem.getClip();

                Start.open(audioStream);
                Start.loop(Clip.LOOP_CONTINUOUSLY);
                Start.start();
            } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void stopStartSound(){
        Start.stop();

    }

    public static void playTwoPlayersSound(){
        {
            try {
                File file = new File("src/ressources/Sounds/TwoPlayers.wav");
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
                TwoPlayers = AudioSystem.getClip();

                TwoPlayers.open(audioStream);
                TwoPlayers.loop(Clip.LOOP_CONTINUOUSLY);
                TwoPlayers.start();
            } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void stopTwoPlayersSound(){
        TwoPlayers.stop();

    }

    public static void playLevelOneSound(){
        {
            try {
                File file = new File("src/ressources/Sounds/LevelOne.wav");
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
                LevelOne = AudioSystem.getClip();

                LevelOne.open(audioStream);
                LevelOne.loop(Clip.LOOP_CONTINUOUSLY);
                LevelOne.start();
            } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void stopLevel1Sound(){
        if (LevelOne != null)
            LevelOne.stop();
    }

    public static void playModeSound(){
        {
            try {
                File file = new File("src/ressources/Sounds/Mode.wav");
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
                Mode = AudioSystem.getClip();

                Mode.open(audioStream);
                Mode.loop(Clip.LOOP_CONTINUOUSLY);
                Mode.start();
            } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void stopModeSound(){
        Mode.stop();

    }

    public static void playKnifeThrowSound(){
        try {
            File file = new File("src/ressources/Sounds/Boing.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            KnifeThrow = AudioSystem.getClip();

            KnifeThrow.open(audioStream);
            KnifeThrow.start();
            if(KnifeThrow.getMicrosecondLength() == KnifeThrow.getMicrosecondPosition()){
                KnifeThrow.stop();
                KnifeThrow.close();
            }
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }

    public static void playKnifeThrow2Sound(){
        try {
            File file = new File("src/ressources/Sounds/Yahoo.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            KnifeThrow2 = AudioSystem.getClip();

            KnifeThrow2.open(audioStream);
            KnifeThrow2.start();
            if(KnifeThrow2.getMicrosecondLength() == KnifeThrow2.getMicrosecondPosition()){
                KnifeThrow2.stop();
                KnifeThrow2.close();
            }
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }

    public static void playTargetHitSound(){
        try {
            File file = new File("src/ressources/Sounds/Hurt.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            TargetHit = AudioSystem.getClip();

            TargetHit.open(audioStream);
            TargetHit.start();
            if(TargetHit.getMicrosecondLength() == TargetHit.getMicrosecondPosition()){
                TargetHit.stop();
                TargetHit.close();
            }
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }

    public static void playTargetDestroyedSound(){
        try {
            File file = new File("src/ressources/Sounds/Breaking.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            TargetDestroyed = AudioSystem.getClip();

            TargetDestroyed.open(audioStream);
            TargetDestroyed.start();
            if(TargetDestroyed.getMicrosecondLength() == TargetDestroyed.getMicrosecondPosition()){
                TargetDestroyed.stop();
                TargetDestroyed.close();
            }
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }

    public static void playSelectedSound(){
        try {
            File file = new File("src/ressources/Sounds/Selected.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            Selected = AudioSystem.getClip();

            Selected.open(audioStream);
            Selected.start();
            if(Selected.getMicrosecondLength() == Selected.getMicrosecondPosition()){
                Selected.stop();
                Selected.close();
            }
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }

    public static void playPauseSound(){
        try {
            File file = new File("src/ressources/Sounds/Pause.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            Pause = AudioSystem.getClip();

            Pause.open(audioStream);
            Pause.start();
            if(Pause.getMicrosecondLength() == Pause.getMicrosecondPosition()){
                Pause.stop();
                Pause.close();
            }
        } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }
}