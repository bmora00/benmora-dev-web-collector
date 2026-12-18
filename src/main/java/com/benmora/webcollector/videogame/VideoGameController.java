package com.benmora.webcollector.videogame;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.benmora.webcollector.core.controller.MediaTypeApi;

@RestController
@RequestMapping("/videogames")
public class VideoGameController implements MediaTypeApi {

    private final VideoGameService videoGameService;

    public VideoGameController(VideoGameService videoGameService) {
        this.videoGameService = videoGameService;
    }

    @Override
    @GetMapping("/collect")
    public void collect() {
        videoGameService.collect();
    }
}
