package com.example.backend.data;

import com.example.backend.classmanagement.ClassEntity;
import com.example.backend.classmanagement.ClassRepository;
import com.example.backend.usermanagement.UserEntity;
import com.example.backend.usermanagement.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private ClassRepository classRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // 创建班级测试数据
        ClassEntity class1 = new ClassEntity();
        class1.setName("计算机科学与技术1班");
        class1.setDescription("计算机科学与技术专业一年级班级");
        classRepository.save(class1);

        ClassEntity class2 = new ClassEntity();
        class2.setName("计算机科学与技术2班");
        class2.setDescription("计算机科学与技术专业二年级班级");
        classRepository.save(class2);

        ClassEntity class3 = new ClassEntity();
        class3.setName("软件工程1班");
        class3.setDescription("软件工程专业一年级班级");
        classRepository.save(class3);

        // 创建用户测试数据
        UserEntity user1 = new UserEntity();
        user1.setUsername("admin");
        user1.setName("管理员");
        user1.setEmail("admin@example.com");
        user1.setPassword("admin123");
        user1.setClassId(class1.getId());
        userRepository.save(user1);

        UserEntity user2 = new UserEntity();
        user2.setUsername("student1");
        user2.setName("学生1");
        user2.setEmail("student1@example.com");
        user2.setPassword("student123");
        user2.setClassId(class1.getId());
        userRepository.save(user2);

        UserEntity user3 = new UserEntity();
        user3.setUsername("student2");
        user3.setName("学生2");
        user3.setEmail("student2@example.com");
        user3.setPassword("student123");
        user3.setClassId(class2.getId());
        userRepository.save(user3);

        UserEntity user4 = new UserEntity();
        user4.setUsername("teacher1");
        user4.setName("老师1");
        user4.setEmail("teacher1@example.com");
        user4.setPassword("teacher123");
        user4.setClassId(class3.getId());
        userRepository.save(user4);
    }
}