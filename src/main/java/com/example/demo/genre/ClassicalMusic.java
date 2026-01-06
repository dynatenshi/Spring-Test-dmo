package com.example.demo.genre;

import org.springframework.stereotype.Component;

@Component("classicalMusic")
public class ClassicalMusic extends Music {
    public ClassicalMusic() {
        super();
        addSong("Ride of the Valkyries");
        addSong("Moonlight Sonata");
        addSong("Fur Elise");
    }
}
