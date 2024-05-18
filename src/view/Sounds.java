package src.view;

import java.io.File;
import java.io.IOException;
import javax.sound.sampled.*;

public class Sounds {
    // Declare static Clip variables for different sounds
    private static Clip Start, Mode, LevelOne, TwoPlayers, Selected, KnifeThrow, KnifeThrowTwo, TargetHit, TargetDestroyed, Pause;
    private static boolean isMuted = false; //Mute flag
    private static final float DEFAULT_VOLUME = 1.0f; //Default volume for all sounds
    private Sounds() {} // Private constructor to prevent instantiation

    
    // Static block to load sound clips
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
      // Method to load a Clip from a file path
    private static Clip loadClip(String path) throws LineUnavailableException, UnsupportedAudioFileException, IOException {
        File file = new File(Window.BASE + Window.TEXTUREPACK + path); // Create a File object using the base directory, texture pack, and the provided path
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(file); // Get an audio input stream from the specified file
        Clip clip = AudioSystem.getClip(); // Obtain a Clip object, which can be used to play, stop, and manipulate the audio data
        clip.open(audioStream); // Open the Clip with the audio stream, making the audio data available for playback
        adjustVolume(clip, DEFAULT_VOLUME); 
        return clip;
    }

    // Singleton instance of Sounds
    public static final Sounds SOUND = new Sounds();

     // Toggle mute state
    public static void toggleMute() {
        isMuted = !isMuted;
    }

    // Plays the music clip on loop if not muted 
    public static void playStartSound(){
        if (!isMuted && Start != null) {
            Start.setFramePosition(0); // Put the clip at the very beginning of the sound 
            Start.loop(Clip.LOOP_CONTINUOUSLY); // Allows for the clip to be continuously looped
            Start.start(); // Starts the clip to play the sound
        }
    }
    // Stops the sounds
    public static void stopStartSound(){
        if (Start != null)
        Start.stop(); // Stops the clip to stop the sound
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

    // Plays the sfx clip once if not muted
    public static void playKnifeThrowSound() {
        if (!isMuted && KnifeThrow != null) {
            try {
                KnifeThrow.setFramePosition(0); // Puts the clip at the very beginning of the sound
                KnifeThrow.start(); // Starts the clip to play the sound
            } catch (Exception e) {
                e.printStackTrace(); // Print an error message for debugging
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

    // Stops all sounds
    public static void stopAllSounds() {
        Clip[] clips = {Start, Mode, LevelOne, TwoPlayers, Selected, KnifeThrow, KnifeThrowTwo, TargetHit, TargetDestroyed, Pause}; // Goes through all the clips
        for (Clip clip : clips) {
            if (clip != null) clip.stop(); // Stops each clip gone through
        }
    }

    // Adjusts volume for a specified clip
    public static void adjustVolume(Clip clip, float volume) {
        if (clip == null) return;
        FloatControl control = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN); // Obtain the FloatControl for the clip, which is used to manipulate the volume level of the audio
        float dB = (float) (Math.log(volume) / Math.log(10.0) * 20.0); // Converts the volume to a decibel value, approriate for volume control
        control.setValue(dB); // Sets the volume level for the specified clip
    }

    // Adjusts volume for all music clips
    public static void adjustVolumeForAllMusic(float volume) {
        Clip[] clips = {Start, Mode, LevelOne, TwoPlayers};  // Goes through all the music clips
        for (Clip clip : clips) {
            if (clip != null) {
                adjustVolume(clip, volume); // Adjusts the volume level for each music clip gone through
            } else {
                System.out.println("Clip is null!"); // Print a message for debugging if the clip doesnt exist
            }
        }
    }

    // Adjusts volume for all sound effects clips
    public static void adjustVolumeForAllSfx(float volume) {
        Clip[] clips = {Selected, KnifeThrow, KnifeThrowTwo, TargetHit, TargetDestroyed, Pause}; // Goes through all the sfx clips
        for (Clip clip : clips) {
            if (clip != null) {
                adjustVolume(clip, volume); // Adjusts the volume level for each sfx clip gone through
            } else {
                System.out.println("Clip is null!"); // Print a message for debugging if the clip doesnt exist
            }
        }
    }

        // Reset volume of a specific clip to default
    public static void resetVolume(Clip clip) {
        adjustVolume(clip, DEFAULT_VOLUME); // Adjusts the volume for the specified clip to the default value
    }
}