package com.ksu.assistant.config;

import com.ksu.assistant.model.*;
import com.ksu.assistant.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    
    private final StudentGroupRepository groupRepository;
    private final LessonRepository lessonRepository;
    private final PlaceRepository placeRepository;
    
    @Override
    public void run(String... args) {
        // Проверяем, есть ли уже данные
        if (groupRepository.count() > 0) {
            return; // Данные уже загружены
        }
        
        System.out.println("📚 Загрузка тестовых данных...");
        
        // Создаем группу
        StudentGroup group = new StudentGroup();
        group.setName("ИВТ-101");
        group.setFaculty("Факультет компьютерных наук");
        group.setYear(1);
        group = groupRepository.save(group);
        
        // Создаем расписание на понедельник
        createLesson(group, "Понедельник", "Высшая математика", 
                    LocalTime.of(9, 40), LocalTime.of(11, 15), 
                    "Корпус Б", "301", Lesson.LessonType.LECTURE, "Иванов И.И.");
        
        createLesson(group, "Понедельник", "Программирование", 
                    LocalTime.of(11, 30), LocalTime.of(13, 5), 
                    "Корпус А", "205", Lesson.LessonType.PRACTICE, "Петров П.П.");
        
        createLesson(group, "Понедельник", "Физика", 
                    LocalTime.of(13, 30), LocalTime.of(15, 5), 
                    "Корпус Б", "401", Lesson.LessonType.LECTURE, "Сидоров С.С.");
        
        // Создаем места
        createPlace("Столовая КГУ", Place.PlaceType.CANTEEN, 
                   57.767, 40.927, "Корпус А", "08:00-17:00");
        
        createPlace("Кафе 'Студенческое'", Place.PlaceType.CAFE, 
                   57.768, 40.928, "Корпус Б", "09:00-20:00");
        
        createPlace("Ксерокс", Place.PlaceType.COPY_CENTER, 
                   57.766, 40.926, "Корпус А", "08:30-18:00");
        
        createPlace("Аптека", Place.PlaceType.PHARMACY, 
                   57.769, 40.929, "Корпус Б", "08:00-22:00");
        
        System.out.println("✅ Тестовые данные загружены!");
        System.out.println("📊 Создано групп: " + groupRepository.count());
        System.out.println("📅 Создано пар: " + lessonRepository.count());
        System.out.println("📍 Создано мест: " + placeRepository.count());
    }
    
    private void createLesson(StudentGroup group, String day, String subject,
                             LocalTime start, LocalTime end, String building,
                             String auditorium, Lesson.LessonType type, String teacher) {
        Lesson lesson = new Lesson();
        lesson.setGroup(group);
        lesson.setDayOfWeek(day);
        lesson.setSubject(subject);
        lesson.setStartTime(start);
        lesson.setEndTime(end);
        lesson.setBuilding(building);
        lesson.setAuditorium(auditorium);
        lesson.setType(type);
        lesson.setTeacher(teacher);
        lessonRepository.save(lesson);
    }
    
    private void createPlace(String name, Place.PlaceType type, double lat, double lon,
                            String nearBuilding, String workHours) {
        Place place = new Place();
        place.setName(name);
        place.setType(type);
        place.setLatitude(lat);
        place.setLongitude(lon);
        place.setNearBuilding(nearBuilding);
        place.setWorkHours(workHours);
        placeRepository.save(place);
    }
}