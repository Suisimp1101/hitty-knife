package src.view;

import java.io.File;
import java.io.IOException;
import javax.sound.sampled.*;

public class Sounds {
    private static Clip Start, Mode, LevelOne, TwoPlayers, Selected, KnifeThrow, KnifeThrowTwo, TargetHit, TargetDestroyed, Pause;
    private static boolean isMuted = false;
    private static final float DEFAULT_VOLUME = 1.0f;
    private Sounds() {}

    static {
        try {
            Start = loadClip("Sounds/Title.wav");
            Mode = loadClip("Sounds/Mode.wav");
            LevelOne = loadClip("Sounds/LevelOne.wav");
            TwoPlayers = loadClip("Sounds/TwoPlayers.wav");
            Selected = loadClip("Sounds/Selected.wav");
            KnifeThrow = loadClip("Sounds/Boing.wav");
            KnifeThrowTwo = loadClip("Sounds/Yahoo.wav");
            TargetHit = loadClip("Sounds/Hurt.wav");
            TargetDestroyed = loadClip("Sounds/Breaking.wav");
            Pause = loadClip("Sounds/Pause.wav");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Clip loadClip(String path) throws LineUnavailableException, UnsupportedAudioFileException, IOException {
        File file = new File(Window.BASE + Window.TEXTUREPACK + path);
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
        Clip clip = AudioSystem.getClip();
        clip.open(audioStream);
        adjustVolume(clip, DEFAULT_VOLUME);
        return clip;
    }

    public static final Sounds SOUND = new Sounds();

    public static void toggleMute() {
        isMuted = !isMuted;
    }


    public static void playStartSound(){
        if (!isMuted && Start != null) {
            Start.setFramePosition(0);
            Start.loop(Clip.LOOP_CONTINUOUSLY);
            Start.start();
        }
    }

    public static void stopStartSound(){
        if (Start != null)
        Start.stop();
    }

    public static void playTwoPlayersSound(){
        if (!isMuted && TwoPlayers != null) {
            Start.setFramePosition(0);
            TwoPlayers.loop(Clip.LOOP_CONTINUOUSLY);
            TwoPlayers.start();
        }
    }

    public static void stopTwoPlayersSound(){
        if (TwoPlayers != null)
        TwoPlayers.stop();
    }

    public static void playLevelOneSound(){
        if (!isMuted && TwoPlayers != null) {
            Start.setFramePosition(0);
            TwoPlayers.loop(Clip.LOOP_CONTINUOUSLY);
            TwoPlayers.start();
        }
    }

    public static void stopLevelOneSound(){
        if (TwoPlayers != null)
        TwoPlayers.stop();
    }

    public static void playModeSound(){
        if (!isMuted && Mode != null) {
            Start.setFramePosition(0);
            Mode.loop(Clip.LOOP_CONTINUOUSLY);
            Mode.start();
        }
    }

    public static void stopModeSound(){
        if (Mode != null)
        Mode.stop();
    }


    public static void playKnifeThrowSound() {
        if (!isMuted && KnifeThrow != null) {
            try {
                KnifeThrow.setFramePosition(0);
                KnifeThrow.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void playKnifeThrowTwoSound() {
        if (!isMuted && KnifeThrowTwo != null) {
            try {
                KnifeThrowTwo.setFramePosition(0);
                KnifeThrowTwo.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void playTargetHitSound() {
        if (!isMuted && TargetHit != null) {
            try {
                TargetHit.setFramePosition(0);
                TargetHit.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void playTargetDestroyedSound() {
        if (!isMuted && TargetDestroyed != null) {
            try {
                TargetDestroyed.setFramePosition(0);
                TargetDestroyed.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void playSelectedSound() {
        if (!isMuted && Selected != null) {
            try {
                Selected.setFramePosition(0);
                Selected.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void playPauseSound() {
        if (!isMuted && Pause != null) {
            try {
                Pause.setFramePosition(0);
                Pause.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void stopAllSounds() {
        Clip[] clips = {Start, Mode, LevelOne, TwoPlayers, Selected, KnifeThrow, KnifeThrowTwo, TargetHit, TargetDestroyed, Pause};
        for (Clip clip : clips) {
            if (clip != null) clip.stop();
        }
    }

    public static void adjustVolume(Clip clip, float volume) {
        if (clip == null) return;
        FloatControl control = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
        float dB = (float) (Math.log(volume) / Math.log(10.0) * 20.0);
        control.setValue(dB);
    }

    public static void adjustVolumeForAllMusic(float volume) {
        Clip[] clips = {Start, Mode, LevelOne, TwoPlayers};
        for (Clip clip : clips) {
            adjustVolume(clip, volume);
        }
    }

    public static void adjustVolumeForAllSfx(float volume) {
        Clip[] clips = {Selected, KnifeThrow, KnifeThrowTwo, TargetHit, TargetDestroyed, Pause};
        for (Clip clip : clips) {
            if (clip != null) {
                adjustVolume(clip, volume);
            } else {
                System.out.println("Clip is null!"); // Print a message for debugging
            }
        }
    }

    public static void resetVolume(Clip clip) {
        adjustVolume(clip, DEFAULT_VOLUME);
    }
}