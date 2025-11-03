package com.example.carros.dtos;

public record CarroResponse(
    Long id,
    String marca,
    String modelo,
    Integer anoFabricacao,
    String cor,
    Double preco,
    String placa
) {}