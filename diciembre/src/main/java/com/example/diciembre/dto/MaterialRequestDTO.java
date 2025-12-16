package com.example.diciembre.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaterialRequestDTO {
    
    private String titulo;

    private String tipo;

    private int edicionPaginas;
}
