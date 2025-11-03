package com.example.carros.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.carros.dtos.CarroRequest;
import com.example.carros.dtos.CarroResponse;
import com.example.carros.entities.Carro;
import com.example.carros.mappers.CarroMapper;
import com.example.carros.repositories.CarroRepository;

import jakarta.persistence.EntityNotFoundException; 

@Service
public class CarroService {

    @Autowired
    private CarroRepository repository;

    // 1. LISTAR TODOS
    public List<CarroResponse> getCarros() {
        return repository.findAll()
                .stream()
                .map(CarroMapper::toDTO)
                .toList();
    }
    
    // 2. BUSCAR POR ID (Lança 404 se não encontrar)
    public CarroResponse getCarroById(long id) {
        return repository.findById(id)
                .map(CarroMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Carro não encontrado para o ID: " + id));
    }

    // 3. REMOVER POR ID (Lança 404 se não existir)
    public void deleteCarroById(long id) {
        // Usamos findById() seguido de orElseThrow() para garantir o lançamento de exceção
        // com a mensagem correta, em vez de apenas existsById()
        
        Carro carro = repository.findById(id)
                            .orElseThrow(() -> new EntityNotFoundException("Carro não encontrado para remoção: ID " + id));
        
        repository.delete(carro);
    }

    // 4. CADASTRAR
    public CarroResponse saveCarro(CarroRequest request) {
        Carro carro = CarroMapper.toEntity(request);
        Carro savedCarro = repository.save(carro);
        return CarroMapper.toDTO(savedCarro);
    }
}