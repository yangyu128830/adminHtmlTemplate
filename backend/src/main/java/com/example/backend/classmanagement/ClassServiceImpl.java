package com.example.backend.classmanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClassServiceImpl implements ClassService {
    @Autowired
    private ClassRepository classRepository;

    @Override
    public List<ClassEntity> getAllClasses() {
        return classRepository.findAll();
    }

    @Override
    public Optional<ClassEntity> getClassById(Long id) {
        return classRepository.findById(id);
    }

    @Override
    public ClassEntity saveClass(ClassEntity classEntity) {
        return classRepository.save(classEntity);
    }

    @Override
    public ClassEntity updateClass(Long id, ClassEntity classEntity) {
        Optional<ClassEntity> existingClass = classRepository.findById(id);
        if (existingClass.isPresent()) {
            ClassEntity updatedClass = existingClass.get();
            updatedClass.setName(classEntity.getName());
            updatedClass.setDescription(classEntity.getDescription());
            return classRepository.save(updatedClass);
        } else {
            throw new RuntimeException("班级不存在，id: " + id);
        }
    }

    @Override
    public void deleteClass(Long id) {
        classRepository.deleteById(id);
    }
}