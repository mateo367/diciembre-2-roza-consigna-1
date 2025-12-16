package com.example.diciembre.mapper;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.List;

import com.example.diciembre.dto.LibroDTO;
import com.example.diciembre.entity.Libro;

public class LibroMapper {
    

    public LibroDTO toDTO(Libro libro){
        if (libro == null) {
            return null;
        }
        return new LibroDTO(libro.getPaginas(), libro.getId(), libro.getTitulo(),libro.getTipo() , libro.isPrestado());
    }

    public Libro toEntity(LibroDTO dto){
        if (dto == null) {
            return null;
        }
        Libro libro = new Libro();
        libro.setTitulo(dto.getTitulo());
        libro.setTipo(dto.getTipo());
        libro.setPaginas(dto.getPaginas());
        libro.setPrestado(dto.isPrestado());
        return libro;
    }

    public List<LibroDTO> toDTOList(List<Libro> libros) {
        if (libros == null) {
            return new ArrayList<>();
        }
        return libros.stream().map(this::toDTO).collect(Collectors.toList());
    }
}
