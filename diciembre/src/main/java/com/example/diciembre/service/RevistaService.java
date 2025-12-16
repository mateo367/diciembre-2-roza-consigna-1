package com.example.diciembre.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.diciembre.entity.Revista;
import com.example.diciembre.repository.RevistaRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class RevistaService {
    @Autowired
    private RevistaRepository RevistaRepository;


    public List<Revista> obtenerTodasLasRevistas() {
        return RevistaRepository.findAll();
    }

    public Revista obtenerRevistaPorId(Long id) throws EntityNotFoundException {
        return RevistaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Revista no encontrada"));
    }

    public Revista crearRevista(Revista revista) {
        return RevistaRepository.save(revista);
    }

    public Revista actualizarRevista(Long id, Revista Revista) throws EntityNotFoundException {
        Revista RevistaExistente = obtenerRevistaPorId(id);
        RevistaExistente.setTitulo(Revista.getTitulo());
        RevistaExistente.setTipo(Revista.getTipo());
        RevistaExistente.setPrestado(Revista.isPrestado());
        RevistaExistente.setEdicion(Revista.getEdicion());
        return RevistaRepository.save(RevistaExistente);
    }

    public void eliminarRevista(Long id) throws EntityNotFoundException {
        Revista revista = obtenerRevistaPorId(id);
        RevistaRepository.delete(revista);
    }
}
