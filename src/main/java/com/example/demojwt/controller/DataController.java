package com.example.demojwt.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DataController {

    @GetMapping("/data")
    public ResponseEntity<List<Map<String, Object>>> getData() {
        // Array estático de datos para la demo
        List<Map<String, Object>> data = Arrays.asList(
            Map.of("id", 1, "nombre", "Producto 1", "precio", 100.50),
            Map.of("id", 2, "nombre", "Producto 2", "precio", 200.75),
            Map.of("id", 3, "nombre", "Producto 3", "precio", 300.25),
            Map.of("id", 4, "nombre", "Producto 4", "precio", 150.00),
            Map.of("id", 5, "nombre", "Producto 5", "precio", 250.90)
        );

        return ResponseEntity.ok(data);
    }
}
