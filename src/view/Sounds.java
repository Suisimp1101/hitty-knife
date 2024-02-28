package src.view;

import java.io.File;
import java.io.IOException;
import javax.sound.sampled.*;

public class Sounds {
    private static Clip Start, Select, Level1, KnifeThrow, TargetHit;
    private Sounds() {}

    public static final Sounds SOUND = new Sounds();


    public static void playStartSound(){
        {
            try {
                File file = new File("src/ressources/Sounds/PortalRadio.wav");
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

    public static void playSelectSound(){
        {
            try {
                File file = new File("src/ressources/Sounds/MarioKartSelect.wav");
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
                Select = AudioSystem.getClip();

                Select.open(audioStream);
                Select.loop(Clip.LOOP_CONTINUOUSLY);
                Select.start();
            } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void stopSelectSound(){
        Select.stop();

    }

    public static void playLevel1Sound(){
        {
            try {
                File file = new File("src/ressources/Sounds/FloralFury.wav");
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
                Level1 = AudioSystem.getClip();

                Level1.open(audioStream);
                Level1.loop(Clip.LOOP_CONTINUOUSLY);
                Level1.start();
            } catch (LineUnavailableException | UnsupportedAudioFileException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void stopLevel1Sound(){
        Level1.stop();

    }

    public static void playKnifeThrowSound(){
        try {
            File file = new File("src/ressources/Sounds/KnifeThrow.wav");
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

    public static void playTargetHitSound(){
        try {
            File file = new File("src/ressources/Sounds/Boom.wav");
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
}