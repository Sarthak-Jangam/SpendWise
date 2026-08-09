package com.spendwise_backend.service;

import com.spendwise_backend.dto.UserDto;
import com.spendwise_backend.entity.Role;
import com.spendwise_backend.entity.User;
import com.spendwise_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User registerUser(UserDto userDto) {
        if(userRepository.findByUsername(userDto.getUsername()).isPresent()){
            throw new RuntimeException("Username is already taken");
        }

        User user=new User();
        user.setUsername(userDto.getUsername());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setRole(Role.USER);
        return userRepository.save(user);
    }
}
