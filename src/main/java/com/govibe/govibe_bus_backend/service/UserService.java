package com.govibe.govibe_bus_backend.service;

import com.govibe.govibe_bus_backend.dto.LoginRequest;
import com.govibe.govibe_bus_backend.model.User;

public interface UserService {

    User register(User user);
    User login(LoginRequest loginRequest);

}
