package com.estudiante.proyecto.service;

import com.estudiante.proyecto.domain.Health;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    @Value("${spring.profiles.active}")
    private String activeProfile;

    public Health getHealth() {
        return new Health("UP", activeProfile);
    }
}