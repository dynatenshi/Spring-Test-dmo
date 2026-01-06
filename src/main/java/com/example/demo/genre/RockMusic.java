package com.example.demo.genre;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("rockMusic")
@Scope("prototype")
public class RockMusic extends Music {
    public RockMusic() {
        super();
        addSong("Sad but True");
        addSong("Iron Head");
        addSong("Paranoid");
    }
}
