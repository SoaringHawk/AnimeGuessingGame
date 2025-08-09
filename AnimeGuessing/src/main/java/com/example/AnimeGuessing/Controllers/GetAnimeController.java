package com.example.AnimeGuessing.Controllers;

import com.example.AnimeGuessing.Models.AnimeLink;
import com.example.AnimeGuessing.utils.AnimeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class GetAnimeController {

    private final AnimeRepository animeRepository;

    public GetAnimeController(AnimeRepository animeRepository){
        this.animeRepository = animeRepository;
    }

    @GetMapping("/animes")
    String home(){
        return "Hello";
    }
    @GetMapping("/api/animes")
    List<AnimeLink> findAll(){
        return null;
    }
}
