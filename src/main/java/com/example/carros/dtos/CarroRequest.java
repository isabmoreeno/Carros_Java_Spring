package com.example.carros.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CarroRequest(
    @NotBlank(message = "Marca é obrigatória")
    @Size(min = 2, max = 50, message = "Marca deve ter entre 2 e 50 caracteres")
    String marca,

    @NotBlank(message = "Modelo é obrigatório")
    @Size(min = 2, max = 100, message = "Modelo deve ter entre 2 e 100 caracteres")
    String modelo,

    @NotNull(message = "Ano de Fabricação é obrigatório")
    @Min(value = 1886, message = "Ano de fabricação deve ser posterior a 1886")
    Integer anoFabricacao,

    @NotBlank(message = "Cor é obrigatória")
    String cor,

    @NotNull(message = "Preço é obrigatório")
    @Min(value = 0, message = "Preço deve ser maior ou igual a 0")
    Double preco,

    @NotBlank(message = "Placa é obrigatória")
    @Size(min = 7, max = 7, message = "Placa deve ter 7 caracteres")
    String placa
) {}