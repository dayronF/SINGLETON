package com.SINGLETON.SINGLETON.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/instructores")
//http://localhost:8080/instructores
public class InstructorController {

    private final com.SINGLETON.SINGLETON.service.EstadisticasService estadisticas;

    public InstructorController(com.SINGLETON.SINGLETON.service.EstadisticasService estadisticas) {
        this.estadisticas = estadisticas;
    }

    @GetMapping
    public String listarInstructores() {
        estadisticas.incrementarInstructores();
        return "Listado de instructores consultado";
    }
}