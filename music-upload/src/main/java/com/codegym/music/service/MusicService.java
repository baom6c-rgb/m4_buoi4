package com.codegym.music.service;

import com.codegym.music.model.Music;

import java.util.ArrayList;
import java.util.List;

public class MusicService implements IMusicService {

    private final List<Music> musicList = new ArrayList<>();

    @Override
    public List<Music> findAll() {
        return musicList;
    }

    @Override
    public void save(Music music) {
        musicList.add(music);
    }
}
