package com.example.jukebox.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.jukebox.entity.Song;
import com.example.jukebox.repository.SongRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/jukebox")
// http://localhost:8080/jukebox
public class SongController {
    
    @Autowired
    private SongRepository songRepository;
    
    @GetMapping("/songs")
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }
    
    @PostMapping("/songs")
    public ResponseEntity<Object> addSongs(@RequestBody List<Song> songs) {
        return ResponseEntity.status(HttpStatus.CREATED).body(songRepository.saveAll(songs));
    }

    @PutMapping("/songs")
    public ResponseEntity<Object> updateSongs(@RequestBody List<Song> songs) {
        for (Song song : songs) {
            if (song.getId() == null || !songRepository.existsById(song.getId())) {
                return ResponseEntity.notFound().build();
            }
        }
        return ResponseEntity.ok(songRepository.saveAll(songs));
    }
    
    @DeleteMapping("/songs/{id}")
    public ResponseEntity<Void> deleteSong(@PathVariable Long id) {
        songRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}