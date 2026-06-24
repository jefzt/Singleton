package com.ejemplo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejemplo.service.EstadisticasService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/instructores")
@RequiredArgsConstructor
public class InstructorController {

    private final EstadisticasService estadisticasService;

    @GetMapping
    public String listarInstructores() {
        estadisticasService.incrementarInstructores();
        return "Listado de instructores consultado";
    }
}