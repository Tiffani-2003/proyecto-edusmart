package com.estudiante.proyecto.controller;

import com.estudiante.proyecto.service.EduSmartAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MarketingController {

    @Autowired
    private EduSmartAIService eduSmartAIService;

    @GetMapping("/marketing/ia")
    public String obtenerRespuestaIA(@RequestParam String pregunta) {
        return eduSmartAIService.generarRespuesta(pregunta);
    }
}