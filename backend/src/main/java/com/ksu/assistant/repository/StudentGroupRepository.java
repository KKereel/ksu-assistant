package com.ksu.assistant.repository;

import com.ksu.assistant.model.StudentGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentGroupRepository extends JpaRepository<StudentGroup, Long> {
    
    Optional<StudentGroup> findByName(String name);
    
    boolean existsByName(String name);
}