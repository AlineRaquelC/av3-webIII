package com.autobots.automanager.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControleEasterEgg {

    @GetMapping("/palavramagica")
    public String easterEgg() {

        return """
                
                paranguamicotirrimirruaru
                
                """;
    }
}
