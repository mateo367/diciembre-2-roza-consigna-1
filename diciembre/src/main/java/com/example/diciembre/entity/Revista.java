package com.example.diciembre.entity;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class Revista extends Material{

    @Positive(message= "la edicion no puede ser negativa")
    @NotNull(message= "la edicion no puede ser 0")
    private int edicion;
    
}
