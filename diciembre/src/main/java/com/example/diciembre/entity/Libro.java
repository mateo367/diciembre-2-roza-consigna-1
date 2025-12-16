package com.example.diciembre.entity;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class Libro extends Material {
    
    @Positive(message= "las paginas no pueden ser negativas")
    @NotNull(message= "las paginas no pueden ser 0")
    private int paginas;
    
}
