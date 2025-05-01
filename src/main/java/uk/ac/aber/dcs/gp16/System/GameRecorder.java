package uk.ac.aber.dcs.gp16.System;
import java.util.ArrayList;
import java.io.File;
import java.util.List;



public class GameRecorder {
    private final List<String> actions = new ArrayList<>();
    private boolean isRecording = false;
    private File tempRecordingFile;


    public void startRecording() {
        isRecording = true;
        actions.clear();
        log("Recording started.");
    }

    public void stopRecording() {
        log("Recording stopped.");
        isRecording = false;
    }

    public void log(String action) {
        if (isRecording) {
            actions.add(action);
        }
    }

    public boolean isRecording() {
        return isRecording;
    }

    public List<String> getActions() {
        return actions;
    }

    public File getTempRecordingFile() {
        return tempRecordingFile;
    }
    public void saveRecordingToFile(String filePath) {
        // Add file saving logic here
    }

    public void discard() {
        actions.clear();
        if (tempRecordingFile != null && tempRecordingFile.exists()) {
            tempRecordingFile.delete();
            stopRecording();
        }
    }
}

