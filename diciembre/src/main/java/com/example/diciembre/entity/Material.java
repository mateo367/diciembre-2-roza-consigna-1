package com.example.diciembre.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "material")
public class Material {
    
    @Id
    @GeneratedValue
    private long id;

    @NotBlank(message = "el titulo no puede estar vacio")
    private String titulo;

    @NotBlank(message = "ingrese un tipo de material (libro, revista)")
    private String tipo;

    private boolean prestado;
}
