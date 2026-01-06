package com.example.demo.genre;

import org.springframework.stereotype.Component;

@Component("rockMusic")
public class RockMusic extends Music {
    public RockMusic() {
        super();
        addSong("Sad but True");
        addSong("Iron Head");
        addSong("Paranoid");
    }
}
