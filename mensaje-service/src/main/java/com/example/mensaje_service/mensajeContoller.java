package com.example.mensaje_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class mensajeContoller {

    @GetMapping("/hola")
    public String hola(){
        return "Hola desde la nube";
    }
}
