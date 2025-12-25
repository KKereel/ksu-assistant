package com.ksu.assistant.controller;

import com.ksu.assistant.model.Place;
import com.ksu.assistant.repository.PlaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/places")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PlaceController {
    
    private final PlaceRepository placeRepository;
    
    // Получить все места
    @GetMapping
    public ResponseEntity<List<Place>> getAllPlaces() {
        return ResponseEntity.ok(placeRepository.findAll());
    }
    
    // Получить места по типу
    @GetMapping("/type/{type}")
    public ResponseEntity<List<Place>> getPlacesByType(@PathVariable Place.PlaceType type) {
        return ResponseEntity.ok(placeRepository.findByType(type));
    }
    
    // Получить места рядом с корпусом
    @GetMapping("/near/{building}")
    public ResponseEntity<List<Place>> getPlacesNearBuilding(@PathVariable String building) {
        return ResponseEntity.ok(placeRepository.findByNearBuilding(building));
    }
}