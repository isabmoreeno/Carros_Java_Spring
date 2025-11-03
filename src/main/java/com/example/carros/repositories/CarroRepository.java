package com.example.carros.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.carros.entities.Carro;

public interface CarroRepository extends JpaRepository<Carro, Long> {
    // Apenas os métodos CRUD padrão. O findByCategoryId foi removido.
}