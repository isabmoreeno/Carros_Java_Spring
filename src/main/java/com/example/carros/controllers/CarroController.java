package com.example.carros.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.carros.dtos.CarroRequest;
import com.example.carros.dtos.CarroResponse;
import com.example.carros.services.CarroService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("carros")
@CrossOrigin // Mantido para permitir requisições de frontend
public class CarroController {

    @Autowired
    private CarroService service;

    // 1. LISTAR TODOS
    @GetMapping
    public ResponseEntity<List<CarroResponse>> getCarros() {
        return ResponseEntity.ok(service.getCarros());
    }

    // NOVO: 2. BUSCAR POR ID
    @GetMapping("{id}")
    public ResponseEntity<CarroResponse> getCarroById(@PathVariable long id) {
        // Chama o Service que pode lançar EntityNotFoundException
        return ResponseEntity.ok(service.getCarroById(id));
    }

    // 3. REMOVER POR ID
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteCarroById(@PathVariable long id) {
        // Chama o Service que pode lançar EntityNotFoundException
        service.deleteCarroById(id);
        return ResponseEntity.noContent().build();
    }

    // 4. CADASTRAR
    @PostMapping
    public ResponseEntity<CarroResponse> saveCarro(@Valid @RequestBody CarroRequest request) {
        CarroResponse response = service.saveCarro(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(location).body(response);
    }
}