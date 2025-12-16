package com.example.diciembre.controller;

import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.diciembre.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/libro")
public class LibroController {
    @Autowired
    private LibroService LibroService;

    @Autowired
    private LibroMapper LibroMapper;

    @GetMapping
    public ResponseEntity<List<MostrarLibroDTO>> obtenerTodosLosLibros() {
        List<Libro> Libros = platoService.obtenerTodosLosLibros();
        List<MostrarPlatoDTO> platosDTO = LibroMapper.toDTOList(Libros);
        return ResponseEntity.ok(platosDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MostrarLibroDTO> obtenerLibroPorId(@PathVariable Long id) {
        Libro libro = LibroService.obtenerLibroPorId(id);
        MostrarLibroDTO LibroDTO = LibroMapper.toDTO(libro);
        return ResponseEntity.ok(LibroDTO);
    }

    @PostMapping
    public ResponseEntity<LibroDTO> crearLibro(@Valid @RequestBody LibroDTO LibroDTO) {
        Libro libro = LibroMapper.toEntity(LibroDTO);
        Libro LibroCreado = LibroService.crearLibro(libro, LibroDTO.getIngredientesIds());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(LibroCreado.getId()).toUri();
        return ResponseEntity.created(location).body(LibroMapper.toDTO(LibroCreado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MostrarLibroDTO> actualizarLibro(@PathVariable Long id,
            @Valid @RequestBody CrearActualizarLibroDTO LibroDTO) {
        Plato plato = LibroMapper.toEntity(LibroDTO);
        Plato platoActualizado =
                platoService.actualizarLibro(id, plato, platoDTO.getIngredientesIds());
        return ResponseEntity.ok(platoMapper.toDTO(platoActualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPlato(@PathVariable Long id) {
        platoService.eliminarPlato(id);
        return ResponseEntity.noContent().build();
    }
}

