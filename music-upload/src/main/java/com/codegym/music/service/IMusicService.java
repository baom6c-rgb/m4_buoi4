package com.codegym.music.service;

import com.codegym.music.model.Music;
import java.util.List;

public interface IMusicService {
    List<Music> findAll();
    void save(Music music);
}
