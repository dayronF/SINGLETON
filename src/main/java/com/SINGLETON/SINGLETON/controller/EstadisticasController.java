package com.SINGLETON.SINGLETON.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SINGLETON.SINGLETON.service.EstadisticasService;

import java.util.Map;

@RestController
@RequestMapping("/estadisticas")
//http://localhost:8080/estadisticas
public class EstadisticasController {

    private final EstadisticasService estadisticas;

    public EstadisticasController(EstadisticasService estadisticas) {
        this.estadisticas = estadisticas;
    }

    @GetMapping
    public Map<String, Integer> obtenerEstadisticas() {
        return Map.of(
            "consultasAprendices",   estadisticas.getTotalAprendices(),
            "consultasInstructores", estadisticas.getTotalInstructores(),
            "consultasProgramas",    estadisticas.getTotalProgramas(),
            "totalConsultas",        estadisticas.getTotalConsultas()
        );
    }
}