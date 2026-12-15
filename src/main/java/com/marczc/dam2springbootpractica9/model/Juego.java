package com.marczc.dam2springbootpractica9.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "juego")
@Data
@NoArgsConstructor
public class Juego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true,length = 100, nullable = false)
    private String titulo;

    @Column(name = "anio_lanzamiento", nullable = false)
    private Integer anioLanzamiento;

    @Column(length = 100, nullable = false)
    private String estudio;

    @Column
    private String descripcion;

    @OneToMany(
            mappedBy = "juego",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Personaje> personajes = new ArrayList<>();

    public String showPersonaje(){
        String listaPersonajes = "";
        for(Personaje personaje : personajes){
            listaPersonajes += personaje.toString() + ", ";
        }
        return listaPersonajes;
    }

    public void addPersonaje(Personaje p){
        if(!personajes.contains(p)){
            personajes.add(p);
            p.setJuego(this);
        }
    }

    public void removePersonaje(Personaje p) {
        if(personajes.contains(p)){
            personajes.remove(p);
            p.setJuego(null);
        }
    }


    public Juego(String titulo, Integer anioLanzamiento, String estudio, String descripcion) {
        this.titulo = titulo;
        this.anioLanzamiento = anioLanzamiento;
        this.estudio = estudio;
        this.descripcion = descripcion;
    }
}
