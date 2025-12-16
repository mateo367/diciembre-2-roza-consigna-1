package com.example.diciembre.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=true)
public class LibroDTO extends MaterialResponseDTO{

    private int paginas;

    public LibroDTO(int paginas, long id, String titulo, String tipo, boolean prestado ){
        super(id, titulo, tipo, prestado);

        this.paginas = paginas;
    }
}
