package com.example.demo;

import com.example.demo.genre.MusicGenre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component("demoApplication")
@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

	private final MusicPlayer musicPlayer;

	@Autowired
	public DemoApplication(MusicPlayer musicPlayer) {
		this.musicPlayer = musicPlayer;
	}

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("name: "+musicPlayer.getName());
		playRock(3);
		playClassical(3);
	}

	public List<String> playRock(int numTimes) {
		return playMusicGenre(numTimes, MusicGenre.ROCK);
	}

	public List<String> playClassical(int numTimes) {
		return playMusicGenre(numTimes, MusicGenre.CLASSICAL);
	}

	private List<String> playMusicGenre(int numTimes, MusicGenre genre) {
		List<String> songs = new ArrayList<>();

		for (int i = 0; i < numTimes; i++) {
			songs.add(musicPlayer.playMusic(genre));
		}

		return songs;
	}
}
