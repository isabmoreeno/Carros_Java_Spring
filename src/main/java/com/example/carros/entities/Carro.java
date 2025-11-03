package com.example.carros.entities;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "TBL_CARRO")
public class Carro implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    private String marca; // 1
    
    @NotBlank
    private String modelo; // 2
    
    @NotNull
    @Min(value = 1886)
    private Integer anoFabricacao; // 3
    
    @NotBlank
    private String cor; // 4
    
    @NotNull
    @Min(value = 0)
    private Double preco; // 5
    
    @NotBlank
    private String placa; // 6 (Único e importante para carro)

    // Construtores, Getters e Setters (omitidos para brevidade, mas devem existir)
    // Usando Lombok (@Data, @NoArgsConstructor, @AllArgsConstructor) simplificaria muito, mas farei manual
    
    public Carro() {}

    public Carro(Long id, String marca, String modelo, Integer anoFabricacao, String cor, Double preco, String placa) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.cor = cor;
        this.preco = preco;
        this.placa = placa;
    }

    // Getters and Setters (Implemente-os conforme o exemplo do Product)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public Integer getAnoFabricacao() { return anoFabricacao; }
    public void setAnoFabricacao(Integer anoFabricacao) { this.anoFabricacao = anoFabricacao; }
    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }
    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    // hashCode e equals baseados no 'id' (copie do Product)
    @Override
    public int hashCode() { /* ... */ return 1; } // Implementar corretamente
    @Override
    public boolean equals(Object obj) { /* ... */ return true; } // Implementar corretamente
}