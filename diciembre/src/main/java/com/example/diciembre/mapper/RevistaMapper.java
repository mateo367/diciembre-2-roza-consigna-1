package com.example.diciembre.mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.diciembre.dto.RevistaDTO;
import com.example.diciembre.entity.Revista;

@Component
public class RevistaMapper {
    public RevistaDTO toDTO(Revista revista){
        if (revista == null) {
            return null;
        }
        return new RevistaDTO(revista.getId(), revista.getTitulo(),revista.getTipo() , revista.isPrestado(), revista.getEdicion());
    }

    public Revista toEntity(RevistaDTO dto){
        if (dto == null) {
            return null;
        }
        Revista revista = new Revista();
        revista.setTitulo(dto.getTitulo());
        revista.setTipo(dto.getTipo());
        revista.setEdicion(dto.getEdicion());
        revista.setPrestado(dto.isPrestado());
        return revista;
    }

    public List<RevistaDTO> toDTOList(List<Revista> revistas) {
        if (revistas == null) {
            return new ArrayList<>();
        }
        return revistas.stream().map(this::toDTO).collect(Collectors.toList());
    }
}
