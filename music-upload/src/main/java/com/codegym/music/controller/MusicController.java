package com.codegym.music.controller;

import com.codegym.music.model.Music;
import com.codegym.music.model.MusicForm;
import com.codegym.music.service.IMusicService;
import com.codegym.music.service.MusicService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.util.FileCopyUtils;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Controller
public class MusicController {

    @Value("${file-upload}")
    private String fileUpload;

    private final IMusicService musicService = new MusicService();

    private final List<String> validExtensions =
            List.of("mp3", "wav", "ogg", "m4p");

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("musics", musicService.findAll());
        return "/index";
    }

    @GetMapping("/upload")
    public ModelAndView showUploadForm() {
        return new ModelAndView("/upload", "musicForm", new MusicForm());
    }

    @PostMapping("/save")
    public ModelAndView save(@ModelAttribute MusicForm musicForm) {
        MultipartFile file = musicForm.getMusicFile();
        String fileName = file.getOriginalFilename();

        if (fileName == null) {
            return new ModelAndView("/upload", "error", "Không có file!");
        }

        String extension = fileName.substring(fileName.lastIndexOf(".") + 1);

        if (!validExtensions.contains(extension.toLowerCase())) {
            return new ModelAndView("/upload", "error",
                    "File không hợp lệ! Chỉ chấp nhận mp3, wav, ogg, m4p.");
        }

        try {
            FileCopyUtils.copy(file.getBytes(), new File(fileUpload + fileName));
        } catch (IOException e) {
            return new ModelAndView("/upload", "error", "Lỗi lưu file!");
        }

        Music music = new Music(musicForm.getId(),
                musicForm.getName(),
                musicForm.getArtist(),
                musicForm.getCategory(),
                fileName);

        musicService.save(music);

        return new ModelAndView("redirect:/");
    }
}
