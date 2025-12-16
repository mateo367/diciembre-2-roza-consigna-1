package com.example.diciembre.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.diciembre.entity.Libro;
import com.example.diciembre.repository.LibroRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class LibroService {
    @Autowired
    private LibroRepository LibroRepository;


    public List<Libro> obtenerTodosLosLibro() {
        return LibroRepository.findAll();
    }

    public Libro obtenerLibroPorId(Long id) throws EntityNotFoundException {
        return LibroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Libro no encontrado"));
    }

    public Libro crearLibro(Libro libro) {
        return LibroRepository.save(libro);
    }

    public Libro actualizarLibro(Long id, Libro libro) throws EntityNotFoundException {
        Libro libroExistente = obtenerLibroPorId(id);
        libroExistente.setTitulo(libro.getTitulo());
        libroExistente.setTipo(libro.getTipo());
        libroExistente.setPrestado(libro.isPrestado());
        libroExistente.setPaginas(libro.getPaginas());
        return LibroRepository.save(libroExistente);
    }

    public void eliminarLibro(Long id) throws EntityNotFoundException {
        Libro libro = obtenerLibroPorId(id);
        LibroRepository.delete(libro);
    }
}
