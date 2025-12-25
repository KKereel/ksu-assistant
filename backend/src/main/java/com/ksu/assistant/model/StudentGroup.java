package com.ksu.assistant.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "student_groups")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentGroup {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String name; // Например: "ИВТ-101"
    
    @Column(nullable = false)
    private String faculty; // Факультет
    
    @Column(nullable = false)
    private Integer year; // Курс (1, 2, 3, 4)
    
    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL)
    private List<Lesson> lessons = new ArrayList<>();
}