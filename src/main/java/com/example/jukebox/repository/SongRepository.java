package com.example.jukebox.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.jukebox.entity.Song;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {
}
