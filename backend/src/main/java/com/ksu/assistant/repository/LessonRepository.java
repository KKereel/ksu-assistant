package com.ksu.assistant.repository;

import com.ksu.assistant.model.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {
    
    // Получить все пары для группы
    List<Lesson> findByGroupId(Long groupId);
    
    // Получить пары для группы на конкретный день
    List<Lesson> findByGroupIdAndDayOfWeek(Long groupId, String dayOfWeek);
    
    // Получить текущую пару
    @Query("SELECT l FROM Lesson l WHERE l.group.id = :groupId " +
           "AND l.dayOfWeek = :dayOfWeek " +
           "AND l.startTime <= :currentTime " +
           "AND l.endTime >= :currentTime")
    Optional<Lesson> findCurrentLesson(Long groupId, String dayOfWeek, LocalTime currentTime);
    
    // Получить следующую пару
    @Query("SELECT l FROM Lesson l WHERE l.group.id = :groupId " +
           "AND l.dayOfWeek = :dayOfWeek " +
           "AND l.startTime > :currentTime " +
           "ORDER BY l.startTime ASC")
    Optional<Lesson> findNextLesson(Long groupId, String dayOfWeek, LocalTime currentTime);
}