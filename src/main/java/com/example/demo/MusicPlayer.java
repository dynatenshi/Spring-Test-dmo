package com.example.demo;

import com.example.demo.genre.Music;
import com.example.demo.genre.MusicGenre;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component("musicPlayer")
@Scope("singleton")
public class MusicPlayer {
    @Value("${music.player.name}")
    private String name;

    private final Music rockMusic;
    private final Music classicalMusic;
    private final Random random = new Random();

    @Autowired
    public MusicPlayer(@Qualifier("rockMusic") Music rockMusic,
                       @Qualifier("classicalMusic") Music classicalMusic) {
        this.rockMusic = rockMusic;
        this.classicalMusic = classicalMusic;
    }

    @PostConstruct
    public void initMusicPlayer() {
        System.out.println("Music Player initiated");
    }

    @PreDestroy
    public void destroyMusicPlayer() {
        System.out.println("Music Player destroyed");
    }

    public String playMusic(MusicGenre musicGenre) {
        List<String> songs = switch (musicGenre) {
            case ROCK -> rockMusic.getSongs();
            case CLASSICAL -> classicalMusic.getSongs();
        };

        if (songs.isEmpty()) {
            return "No songs available";
        }

        int songIndex = random.nextInt(songs.size());
        String song = songs.get(songIndex);

        System.out.println("Playing song: "+song);
        return song;
    }

    public String getName() {
        return name;
    }
}
