package com.example.AnimeGuessing;

import com.example.AnimeGuessing.Models.AnimeLink;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AnimeGuessingApplication {
	private static final Logger log = LoggerFactory.getLogger(AnimeGuessingApplication.class);
	public static void main(String[] args) {

		SpringApplication.run(AnimeGuessingApplication.class, args);
		log.info("Application Started Successfully");
	}

	@Bean
	CommandLineRunner runner(){
		return args -> {
			AnimeLink anime = new AnimeLink("youtube.com", "Naruto");
		};
	}
}
