package com.govibe.govibe_bus_backend.service.impl;

import com.govibe.govibe_bus_backend.dto.LoginRequest;
import com.govibe.govibe_bus_backend.model.User;
import com.govibe.govibe_bus_backend.repository.UserRepository;
import com.govibe.govibe_bus_backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User register(User user) {
        String encodePassword = passwordEncoder.encode(user.getUserPassword());
        user.setUserPassword(encodePassword);
        return userRepository.save(user);
    }

    @Override
    public User login(LoginRequest loginRequest) {
        User user = userRepository.findByUserEmail(loginRequest.getUserEmail());
        if (user == null){
            throw new RuntimeException("User not found");
        }

        boolean isPasswordMatch = passwordEncoder.matches(
                loginRequest.getUserPassword(),
                user.getUserPassword()
        );

        if (!isPasswordMatch){
            throw new RuntimeException("Invalid password!!");
        }

        return user;
    }
}
