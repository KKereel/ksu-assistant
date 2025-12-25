package com.ksu.assistant.repository;

import com.ksu.assistant.model.Place;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Long> {
    
    List<Place> findByType(Place.PlaceType type);
    
    List<Place> findByNearBuilding(String building);
}