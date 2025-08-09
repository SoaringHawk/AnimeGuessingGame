package com.example.AnimeGuessing.Models;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

public class AnimeLink {
    public String link;
    public String animeName;

    public AnimeLink(String link, String animeName){
        this.link = link;
        this.animeName = animeName;
    }

    public String getAnimeName() {
        return animeName;
    }

    public void setAnimeName(String animeName) {
        this.animeName = animeName;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }


}
