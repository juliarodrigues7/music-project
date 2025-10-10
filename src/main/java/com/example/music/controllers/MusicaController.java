package com.example.music.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/musica")
public class MusicaController {

    @GetMapping
    public ResponseEntity<?> listarMusicas() {
        return ResponseEntity.ok("OK");
    }
}
