package com.example.design_patterns.adapter;

public class AudioPlayer {
    private MediaAdapter adapter = new MediaAdapter();

    public void play(String fileType, String fileName) {
        adapter.play(fileType, fileName);
    }
}