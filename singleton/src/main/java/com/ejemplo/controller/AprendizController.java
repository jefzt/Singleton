package com.ejemplo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejemplo.service.EstadisticasService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/aprendices")
@RequiredArgsConstructor
public class AprendizController {

    private final EstadisticasService estadisticasService;

    @GetMapping
    public String listarAprendices() {
        estadisticasService.incrementarAprendices();
        return "Listado de aprendices consultado";
    }
}