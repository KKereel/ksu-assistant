package com.ksu.assistant.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "places")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Place {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name; // Название места
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PlaceType type;
    
    @Column(nullable = false)
    private Double latitude;
    
    @Column(nullable = false)
    private Double longitude;
    
    private String nearBuilding; // Рядом с каким корпусом
    
    private String workHours; // Часы работы
    
    private String description;
    
    public enum PlaceType {
        CANTEEN,      // Столовая
        CAFE,         // Кафе
        COPY_CENTER,  // Ксерокс
        PHARMACY,     // Аптека
        STATIONERY,   // Канцтовары
        ATM,          // Банкомат
        OTHER         // Другое
    }
}