package uk.ac.aber.dcs.gp16.System;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class Sounds {
    private static Sounds instance;

    private boolean sfxOn;
    private boolean musicOn;
    private final Map<String, MediaPlayer> soundMap = new HashMap<>();

    private Sounds(boolean sfxOn, boolean musicOn) {
        this.sfxOn = sfxOn;
        this.musicOn = musicOn;
        loadSound("BackgroundMusic", "/ASSETS/SoundEffects/BackgroundMusic.mp3");
        loadSound("ButtonPressed", "/ASSETS/SoundEffects/ButtonPressed.mp3");
        loadSound("Confirmed", "/ASSETS/SoundEffects/ButtonPressed.mp3");
        loadSound("SliderSoundEffect", "/ASSETS/SoundEffects/SliderSoundEffect.mp3");
        loadSound("Shuffle", "/ASSETS/SoundEffects/Shuffle.mp3");
    }

    public static Sounds getInstance() {
        if (instance == null) {
            instance = new Sounds(true, true); // Default to on
        }
        return instance;
    }

    public static void initialize(boolean sfxOn, boolean musicOn) {
        if (instance == null) {
            instance = new Sounds(sfxOn, musicOn);
        } else {
            instance.setSfxOn(sfxOn);
            instance.setMusicOn(musicOn);
        }
    }

    private void loadSound(String key, String resourcePath) {
        try {
            URL soundURL = getClass().getResource(resourcePath);
            if (soundURL != null) {
                Media sound = new Media(soundURL.toExternalForm());
                MediaPlayer player = new MediaPlayer(sound);

                if (key.equals("BackgroundMusic")) {
                    player.setCycleCount(MediaPlayer.INDEFINITE);
                }

                soundMap.put(key, player);
            } else {
                System.err.println("Sound file not found: " + resourcePath);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void playSound(String key) {
        if (sfxOn && soundMap.containsKey(key)) {
            MediaPlayer player = soundMap.get(key);
            player.stop(); // Restart from beginning
            player.play();
        }
    }

    public void playBackgroundMusic() {
        if (musicOn && soundMap.containsKey("BackgroundMusic")) {
            MediaPlayer player = soundMap.get("BackgroundMusic");
            if (player.getStatus() != MediaPlayer.Status.PLAYING) {
                player.play();
            }
        }
    }

    public void stopBackgroundMusic() {
        if (soundMap.containsKey("BackgroundMusic")) {
            MediaPlayer player = soundMap.get("BackgroundMusic");
            player.stop();
        }
    }

    public void pauseBackgroundMusic() {
        if (soundMap.containsKey("BackgroundMusic")) {
            MediaPlayer player = soundMap.get("BackgroundMusic");
            if (player.getStatus() == MediaPlayer.Status.PLAYING) {
                player.pause();
            }
        }
    }

    public void resumeBackgroundMusic() {
        if (musicOn && soundMap.containsKey("BackgroundMusic")) {
            MediaPlayer player = soundMap.get("BackgroundMusic");
            if (player.getStatus() == MediaPlayer.Status.PAUSED) {
                player.play();
            }
        }
    }

    // --- Runtime toggles ---
    public void setSfxOn(boolean sfxOn) {
        this.sfxOn = sfxOn;
    }

    public boolean isSfxOn() {
        return sfxOn;
    }

    public void setMusicOn(boolean musicOn) {
        this.musicOn = musicOn;
        if (musicOn) {
            playBackgroundMusic();
        } else {
            stopBackgroundMusic();
        }
    }

    public boolean isMusicOn() {
        return musicOn;
    }

    // Convenience methods
    public void playButtonSound() {
        playSound("ButtonPressed");
    }

    public void playConfirmedSound() {
        playSound("Confirmed");
    }
    public void playSliderSoundEffect(){
        playSound("SliderSoundEffect");
    }
    public void playShuffleSound(){
        playSound("Shuffle");
    }
    public Map<String, MediaPlayer> getSoundMap() {
        return soundMap;
    }
}
