package uk.ac.aber.dcs.gp16.System;

public class Settings {
    private boolean recording;
    private boolean grid;
    private boolean music;
    private boolean sfx;

    public Settings() {
        recording = false;
        grid = false;
        music = true;
        sfx = true;
    }

    public boolean isRecording() {
        return recording;
    }

    public void setRecording(boolean recording) {
        this.recording = recording;
    }

    public boolean isGrid() {
        return grid;
    }

    public void setGrid(boolean grid) {
        this.grid = grid;
    }

    public boolean isMusic() {
        return music;
    }

    public void setMusic(boolean music) {
        this.music = music;
    }

    public boolean isSfx() {
        return sfx;
    }

    public void setSfx(boolean sfx) {
        this.sfx = sfx;
    }
}
