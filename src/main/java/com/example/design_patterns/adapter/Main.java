package com.example.design_patterns.adapter;

public class Main {
    public static void main(String[] args) {
        AudioPlayer player = new AudioPlayer();
        player.play("mp4", "song1.mp4");
        player.play("vlc", "movie.vlc");
        player.play("avi", "video.avi");
    }
}
