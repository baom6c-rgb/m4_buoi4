package com.codegym.music.model;

import org.springframework.web.multipart.MultipartFile;

public class MusicForm {

    private int id;
    private String name;
    private String artist;
    private String category;
    private MultipartFile musicFile;

    public MusicForm() {}

    public MusicForm(int id, String name, String artist, String category, MultipartFile musicFile) {
        this.id = id;
        this.name = name;
        this.artist = artist;
        this.category = category;
        this.musicFile = musicFile;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public MultipartFile getMusicFile() { return musicFile; }
    public void setMusicFile(MultipartFile musicFile) { this.musicFile = musicFile; }
}
