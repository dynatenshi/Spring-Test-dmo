package com.example.demo;

import com.example.demo.genre.MusicGenre;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;

@SpringBootTest
class DemoApplicationTests {
	@MockitoBean
	private MusicPlayer musicPlayer;

	@Autowired
	private DemoApplication demoApplication;

	@Test
	void contextLoads() {
		Mockito.reset(musicPlayer);

		Mockito.when(musicPlayer.playMusic(MusicGenre.ROCK)).thenReturn("Sad but True");

		List<String> result = demoApplication.playRock(1);

		Mockito.verify(musicPlayer).playMusic(MusicGenre.ROCK);

		Assertions.assertEquals(1, result.size());
		Assertions.assertEquals("Sad but True", result.get(0));
	}

}
