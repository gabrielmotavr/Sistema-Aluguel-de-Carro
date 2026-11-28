package com.example.sistemaAluguelCarro.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class UserConfig {

    private String userUsername;

    private String userPassword;

    private String adminUsername;

    private String adminPassword;

    public String getUserUsername() {
        return userUsername;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public String getAdminUsername() {
        return adminUsername;
    }

    public String getAdminPassword() {
        return adminPassword;
    }
}
