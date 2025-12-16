package com.example.diciembre.dto;

import lombok.Data;


@Data
public abstract class MaterialResponseDTO{

    public MaterialResponseDTO(long id, String titulo, String tipo, boolean prestado) {
    }

    private long id;

    private String titulo;

    private String tipo;

    private boolean prestado;

    
}
