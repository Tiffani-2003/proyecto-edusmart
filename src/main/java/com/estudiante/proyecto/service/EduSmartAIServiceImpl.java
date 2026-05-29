package com.estudiante.proyecto.service;

import org.springframework.stereotype.Service;

@Service
public class EduSmartAIServiceImpl implements EduSmartAIService {

    @Override
    public String generarRespuesta(String pregunta) {
        // Aquí irá la lógica de tu IA
        return "Respuesta simulada para: " + pregunta;
    }
}