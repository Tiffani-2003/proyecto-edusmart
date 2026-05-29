package com.estudiante.proyecto.domain;

public class Health {

    private String status;
    private String profile;

    public Health(String status, String profile) {
        this.status = status;
        this.profile = profile;
    }

    public String getStatus() {
        return status;
    }

    public String getProfile() {
        return profile;
    }
}