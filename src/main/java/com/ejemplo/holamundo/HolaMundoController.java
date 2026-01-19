package com.ejemplo.holamundo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaMundoController {

    @GetMapping("/")
    public String holaMundo() {
        return "Hola Mundo desde Spring Boot - Reyder";
    }

    @GetMapping("/saludo")
    public String saludo() {
        return "Bienvenido a mi primera aplicación Spring Boot";
    }

}