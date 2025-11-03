package com.example.carros.mappers;

import com.example.carros.dtos.CarroRequest;
import com.example.carros.dtos.CarroResponse;
import com.example.carros.entities.Carro;


public class CarroMapper {

    public static Carro toEntity(CarroRequest request) {
        Carro c = new Carro();
        c.setMarca(request.marca());
        c.setModelo(request.modelo());
        c.setAnoFabricacao(request.anoFabricacao());
        c.setCor(request.cor());
        c.setPreco(request.preco());
        c.setPlaca(request.placa());
        return c;
    }

    public static CarroResponse toDTO(Carro carro) {
        return new CarroResponse(
            carro.getId(),
            carro.getMarca(),
            carro.getModelo(),
            carro.getAnoFabricacao(),
            carro.getCor(),
            carro.getPreco(),
            carro.getPlaca()
        );
    }
}