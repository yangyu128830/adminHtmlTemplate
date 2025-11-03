package com.example.backend.classmanagement;

import java.util.List;
import java.util.Optional;

public interface ClassService {
    List<ClassEntity> getAllClasses();
    Optional<ClassEntity> getClassById(Long id);
    ClassEntity saveClass(ClassEntity classEntity);
    ClassEntity updateClass(Long id, ClassEntity classEntity);
    void deleteClass(Long id);
}