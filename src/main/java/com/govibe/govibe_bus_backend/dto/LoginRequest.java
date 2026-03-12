package com.govibe.govibe_bus_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {

    private String userEmail;
    private String userPassword;

}
