package com.example.diciembre.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=true)
public class RevistaDTO extends MaterialResponseDTO{
    
    private int edicion;

    public RevistaDTO(long id, String titulo, String tipo, boolean prestado, int edicion){
        super(id, titulo, tipo, prestado);

        this.edicion = edicion;
    }

}
