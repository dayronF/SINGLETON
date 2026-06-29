package com.SINGLETON.SINGLETON.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SINGLETON.SINGLETON.service.EstadisticasService;

@RestController
@RequestMapping("/programas")
//http://localhost:8080/programas
public class ProgramaController {

    private final EstadisticasService estadisticas;

    public ProgramaController(EstadisticasService estadisticas) {
        this.estadisticas = estadisticas;
    }

    @GetMapping
    public String listarProgramas() {
        estadisticas.incrementarProgramas();
        return "Listado de programas consultado";
    }
}