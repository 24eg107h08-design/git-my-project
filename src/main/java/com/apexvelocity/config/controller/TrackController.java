package com.apexvelocity.controller;

import com.apexvelocity.model.Track;
import com.apexvelocity.repository.TrackRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tracks")
@Tag(name = "Tracks", description = "9 racing maps and track metadata")
public class TrackController {
    private final TrackRepository trackRepository;

    public TrackController(TrackRepository trackRepository) {
        this.trackRepository = trackRepository;
    }

    @GetMapping
    @Operation(summary = "List all 9 tracks")
    public ResponseEntity<List<Track>> list() {
        return ResponseEntity.ok(trackRepository.findAll());
    }
}
