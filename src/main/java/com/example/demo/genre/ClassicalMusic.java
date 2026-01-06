package com.example.demo.genre;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("classicalMusic")
@Scope("prototype")
public class ClassicalMusic extends Music {
    public ClassicalMusic() {
        super();
        addSong("Ride of the Valkyries");
        addSong("Moonlight Sonata");
        addSong("Fur Elise");
    }
}
