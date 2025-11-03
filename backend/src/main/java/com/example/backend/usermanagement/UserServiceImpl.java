package com.example.backend.usermanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<UserEntity> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public UserEntity saveUser(UserEntity userEntity) {
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
        return userRepository.save(userEntity);
    }

    @Override
    public UserEntity updateUser(Long id, UserEntity userEntity) {
        Optional<UserEntity> existingUser = userRepository.findById(id);
        if (existingUser.isPresent()) {
            UserEntity updatedUser = existingUser.get();
            updatedUser.setUsername(userEntity.getUsername());
            updatedUser.setName(userEntity.getName());
            updatedUser.setEmail(userEntity.getEmail());
            updatedUser.setClassId(userEntity.getClassId());
            // 如果密码不为空，则更新密码
            if (userEntity.getPassword() != null && !userEntity.getPassword().isEmpty()) {
                updatedUser.setPassword(passwordEncoder.encode(userEntity.getPassword()));
            }
            return userRepository.save(updatedUser);
        } else {
            throw new RuntimeException("用户不存在，id: " + id);
        }
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}