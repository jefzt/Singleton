package com.ejemplo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejemplo.service.EstadisticasService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/programas")
@RequiredArgsConstructor
public class ProgramaController {

    private final EstadisticasService estadisticasService;

    @GetMapping
    public String listarProgramas() {
        estadisticasService.incrementarProgramas();
        return "Listado de programas consultado";
    }
}