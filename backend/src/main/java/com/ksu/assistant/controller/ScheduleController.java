package com.ksu.assistant.controller;

import com.ksu.assistant.dto.LessonDTO;
import com.ksu.assistant.model.Lesson;
import com.ksu.assistant.repository.LessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/schedule")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ScheduleController {
    
    private final LessonRepository lessonRepository;
    
    // Получить расписание на сегодня для группы
    @GetMapping("/today/{groupId}")
    public ResponseEntity<List<LessonDTO>> getTodaySchedule(@PathVariable Long groupId) {
        String dayOfWeek = java.time.LocalDate.now()
            .getDayOfWeek()
            .getDisplayName(TextStyle.FULL, new Locale("ru"));
        
        List<LessonDTO> lessons = lessonRepository
            .findByGroupIdAndDayOfWeek(groupId, dayOfWeek)
            .stream()
            .map(LessonDTO::fromEntity)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(lessons);
    }
    
    // Получить текущую пару
    @GetMapping("/current/{groupId}")
    public ResponseEntity<LessonDTO> getCurrentLesson(@PathVariable Long groupId) {
        String dayOfWeek = java.time.LocalDate.now()
            .getDayOfWeek()
            .getDisplayName(TextStyle.FULL, new Locale("ru"));
        LocalTime now = LocalTime.now();
        
        return lessonRepository
            .findCurrentLesson(groupId, dayOfWeek, now)
            .map(LessonDTO::fromEntity)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.noContent().build());
    }
    
    // Получить следующую пару
    @GetMapping("/next/{groupId}")
    public ResponseEntity<LessonDTO> getNextLesson(@PathVariable Long groupId) {
        String dayOfWeek = java.time.LocalDate.now()
            .getDayOfWeek()
            .getDisplayName(TextStyle.FULL, new Locale("ru"));
        LocalTime now = LocalTime.now();
        
        return lessonRepository
            .findNextLesson(groupId, dayOfWeek, now)
            .map(LessonDTO::fromEntity)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.noContent().build());
    }
    
    // Получить все пары для группы
    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<LessonDTO>> getGroupSchedule(@PathVariable Long groupId) {
        List<LessonDTO> lessons = lessonRepository
            .findByGroupId(groupId)
            .stream()
            .map(LessonDTO::fromEntity)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(lessons);
    }
}