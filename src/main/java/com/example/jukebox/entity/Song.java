package com.example.jukebox.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name="songs")
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name="title")
    private String title;

    @Column(name="artist")
    private String artist;

    @Column(name="genre")
    private String genre;

    @Column(name="duration")
    private String duration;

    @Column(name="image")
    private String image;

    @ManyToMany(mappedBy = "songs")
    private List<Playlist> playlists = new ArrayList<>();

    //costruttori

    public Song() {}

    public Song(String title, String artist, String genre, String duration, String image) {
        this.title = title;
        this.artist = artist;
        this.genre = genre;
        this.duration = duration;
        this.image = image;
    }

    //Get e Set
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    //image
    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

}