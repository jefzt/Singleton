package com.ejemplo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejemplo.service.EstadisticasService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/estadisticas")
@RequiredArgsConstructor
public class EstadisticasController {

    private final EstadisticasService estadisticasService;

    @GetMapping
    public String obtenerEstadisticas() {
        return "Total consultas aprendices: " + estadisticasService.getTotalAprendices()
                + " | Total consultas instructores: " + estadisticasService.getTotalInstructores()
                + " | Total consultas programas: " + estadisticasService.getTotalProgramas()
                + " | Total general: " + estadisticasService.getTotalConsultas();
    }
}