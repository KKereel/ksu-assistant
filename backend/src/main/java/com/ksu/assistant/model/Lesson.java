package com.ksu.assistant.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Entity
@Table(name = "lessons")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lesson {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String subject;
    
    @Column(nullable = false)
    private LocalTime startTime;
    
    @Column(nullable = false)
    private LocalTime endTime;
    
    @Column(nullable = false)
    private String building;
    
    @Column(nullable = false)
    private String auditorium;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LessonType type;
    
    @Column(nullable = false)
    private String dayOfWeek; // Понедельник, Вторник и т.д.
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private StudentGroup group;
    
    private String teacher;
    
    public enum LessonType {
        LECTURE,    // Лекция
        PRACTICE,   // Практика
        LAB         // Лабораторная
    }
}