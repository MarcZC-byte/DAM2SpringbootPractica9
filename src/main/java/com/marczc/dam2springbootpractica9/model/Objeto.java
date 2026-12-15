package com.marczc.dam2springbootpractica9.model;

import com.marczc.dam2springbootpractica9.enums.Rareza;
import com.marczc.dam2springbootpractica9.enums.Tipo;
import jakarta.persistence.*;
import jdk.jfr.Name;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@Table(name = "objeto")
public class Objeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 80, nullable = false, unique = true)
    private String nombre;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Tipo tipo;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Rareza rareza;

    @Column(nullable = false)
    private Integer calidad;

    @Column(nullable = false)
    private String descripcion;

    @ToString.Exclude
    @OneToMany(
            mappedBy = "objeto",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY
    )
    private List<ObjetoRecogido> partidas = new ArrayList<>();

    public Objeto(String nombre, Tipo tipo, Rareza rareza, Integer calidad, String descripcion) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.rareza = rareza;
        this.calidad = calidad;
        this.descripcion = descripcion;
    }
}
