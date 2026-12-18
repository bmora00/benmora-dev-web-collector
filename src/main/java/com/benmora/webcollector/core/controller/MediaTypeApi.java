package com.benmora.webcollector.core.controller;
import org.springframework.web.bind.annotation.PostMapping;


public interface MediaTypeApi {

    @PostMapping("/collect")
    void collect();
}
