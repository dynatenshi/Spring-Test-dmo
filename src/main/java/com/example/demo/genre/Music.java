package com.example.demo.genre;

import java.util.ArrayList;
import java.util.List;

public abstract class Music {
    private final List<String> songs;

    protected Music() {
        songs = new ArrayList<>();
    }

    protected void addSong(String songName) {
       songs.add(songName);
    }

    public List<String> getSongs() {
        return new ArrayList<>(songs);
    }
}
