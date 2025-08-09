package com.example.AnimeGuessing.utils;

import com.example.AnimeGuessing.Models.AnimeLink;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AnimeRepository {
    private List<AnimeLink> animeLinks = new ArrayList<>();
    List<AnimeLink> findAll(){
        return animeLinks;
    }

    @PostConstruct
    private void init(){
        animeLinks.add(new AnimeLink("youtube.com", "Naruto"));

        animeLinks.add(new AnimeLink("youtube.com", "One Piece"));
    }
}
