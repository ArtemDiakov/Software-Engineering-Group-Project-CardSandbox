package uk.ac.aber.dcs.gp16.System;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SoundsTests {

    private Sounds sounds;

    @BeforeAll
    public static void initJavaFX() {
        javafx.application.Platform.startup(() -> {});
    }


    @BeforeEach
    public void setUp() throws Exception {
        // Resetting the singleton instance directly in setUp
        var instanceField = Sounds.class.getDeclaredField("instance");
        instanceField.setAccessible(true);
        instanceField.set(null, null); // Reset singleton

        // Initialize the Sounds object with default flags
        Sounds.initialize(true, true); // SFX and Music on
        sounds = Sounds.getInstance();
    }

    @Test
    public void testInitialFlags() {
        // Check if the initial flags for SFX and music are true
        assertTrue(sounds.isSfxOn(), "SFX should be ON by default");
        assertTrue(sounds.isMusicOn(), "Music should be ON by default");
    }

    @Test
    public void testToggleMusicOff() {
        sounds.setMusicOn(false);
        assertFalse(sounds.isMusicOn(), "Music should be OFF after toggling");
    }

    @Test
    public void testToggleSfxOff() {
        sounds.setSfxOn(false);
        assertFalse(sounds.isSfxOn(), "SFX should be OFF after toggling");
    }

    @Test
    public void testPlaySoundSfxOff() {
        sounds.setSfxOn(false);
        // Simulate an attempt to play a sound with SFX off
        sounds.playButtonSound();
        assertTrue(sounds.getSoundMap().containsKey("ButtonPressed"),
                "Sound map should still contain the sound even if SFX is OFF");
    }

    @Test
    public void testPlaySoundSfxOn() {
        sounds.setSfxOn(true);
        // Simulate an attempt to play a sound with SFX on
        sounds.playButtonSound();
        assertTrue(sounds.getSoundMap().containsKey("ButtonPressed"),
                "Sound map should contain the sound when SFX is ON");
    }

    @Test
    public void testPlayBackgroundMusicWhenMusicOn() {
        sounds.setMusicOn(true);
        sounds.playBackgroundMusic(); // Simulate playing background music
        assertTrue(sounds.getSoundMap().containsKey("BackgroundMusic"),
                "Sound map should contain background music when Music is ON");
    }

    @Test
    public void testStopBackgroundMusic() {
        // Simulate stopping background music
        sounds.stopBackgroundMusic();
        assertTrue(sounds.getSoundMap().containsKey("BackgroundMusic"),
                "Sound map should still contain background music even after stopping");
    }
}
