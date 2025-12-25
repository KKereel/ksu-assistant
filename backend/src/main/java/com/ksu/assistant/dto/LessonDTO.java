package com.ksu.assistant.dto;

import com.ksu.assistant.model.Lesson;
import java.time.LocalTime;

public class LessonDTO {
    
    private Long id;
    private String subject;
    private LocalTime startTime;
    private LocalTime endTime;
    private String building;
    private String auditorium;
    private String type;
    private String dayOfWeek;
    private String teacher;
    
    public LessonDTO() {}
    
    public LessonDTO(Long id, String subject, LocalTime startTime, LocalTime endTime,
                    String building, String auditorium, String type, String dayOfWeek, String teacher) {
        this.id = id;
        this.subject = subject;
        this.startTime = startTime;
        this.endTime = endTime;
        this.building = building;
        this.auditorium = auditorium;
        this.type = type;
        this.dayOfWeek = dayOfWeek;
        this.teacher = teacher;
    }
    
    // Конвертер из Entity в DTO
    public static LessonDTO fromEntity(Lesson lesson) {
        return new LessonDTO(
            lesson.getId(),
            lesson.getSubject(),
            lesson.getStartTime(),
            lesson.getEndTime(),
            lesson.getBuilding(),
            lesson.getAuditorium(),
            lesson.getType().name(),
            lesson.getDayOfWeek(),
            lesson.getTeacher()
        );
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    
    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    
    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
    
    public String getBuilding() { return building; }
    public void setBuilding(String building) { this.building = building; }
    
    public String getAuditorium() { return auditorium; }
    public void setAuditorium(String auditorium) { this.auditorium = auditorium; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }
    
    public String getTeacher() { return teacher; }
    public void setTeacher(String teacher) { this.teacher = teacher; }
}