// package com.example.jukebox.controller;

package com.example.jukebox.controller;

import com.example.jukebox.entity.Playlist;
import com.example.jukebox.repository.PlaylistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/jukebox")
public class PlaylistController {

    @Autowired
    private PlaylistRepository playlistRepository;

    // GET /playlists/{userId} → restituisce tutte le playlist di un utente
    @GetMapping("/playlists/{userId}")
    public ResponseEntity<List<Playlist>> getPlaylists(@PathVariable Long userId) {
        List<Playlist> playlists = playlistRepository.findByUserId(userId);
        return ResponseEntity.ok(playlists); // ← restituisce direttamente l'array
    }
    
    // POST /playlists → crea una nuova playlist
    @PostMapping("/playlists")
    public ResponseEntity<?> createPlaylist(@RequestBody Map<String, Object> request) {
        String name = (String) request.get("name");
        Long userId = null;

        Object userIdObj = request.get("userId");
        if (userIdObj instanceof Integer) {
            userId = ((Integer) userIdObj).longValue();
        } else if (userIdObj instanceof Long) {
            userId = (Long) userIdObj;
        }

        if (name == null || name.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Nome playlist obbligatorio"));
        }
        if (userId == null || userId <= 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "ID utente non valido"));
        }

        Playlist playlist = new Playlist();
        playlist.setName(name.trim());
        playlist.setUserId(userId);
        // songs rimane vuota

        Playlist saved = playlistRepository.save(playlist);

        Map<String, Object> response = new HashMap<>();
        response.put("id", saved.getId());
        response.put("name", saved.getName());
        response.put("user_id", saved.getUserId());
        response.put("songs", saved.getSongIds());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}