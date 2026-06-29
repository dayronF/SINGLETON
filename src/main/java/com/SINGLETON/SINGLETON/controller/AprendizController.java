package com.SINGLETON.SINGLETON.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SINGLETON.SINGLETON.service.EstadisticasService;

@RestController
@RequestMapping("/aprendices")
//http://localhost:8080/aprendices
public class AprendizController {

    private final com.SINGLETON.SINGLETON.service.EstadisticasService estadisticas;

    public AprendizController(EstadisticasService estadisticas) {
        this.estadisticas = estadisticas;
    }

    @GetMapping
    public String listarAprendices() {
        estadisticas.incrementarAprendices();
        return "Listado de aprendices consultado";
    }
}