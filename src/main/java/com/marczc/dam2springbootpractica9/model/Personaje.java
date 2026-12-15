package com.marczc.dam2springbootpractica9.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "personaje")
@Data
@NoArgsConstructor
public class Personaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true,length = 50, nullable = false)
    private String nombre;

    @Column(name = "vida_inicial", nullable = false)
    private Integer vidaInicial;

    @Column(nullable = false, precision = 3, scale = 1)
    private BigDecimal velocidad;

    @Column
    private String descripcion;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(
            name = "juego_id",
            foreignKey = @ForeignKey(name = "FK_PJ_JUEGO")
    )
    private Juego juego;

    @OneToMany(
            mappedBy = "personaje",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY
    )
    @ToString.Exclude
    private List<Partida> partidas = new ArrayList<>();

    public String showPartida(){
        String listaPartida = "";
        for(Partida partida : partidas){
            listaPartida += partida.toString() + ", ";
        }
        return listaPartida;
    }

    public void addPartida(Partida p){
        if(!partidas.contains(p)){
            partidas.add(p);
            p.setPersonaje(this);
        }
    }

    public void removePartida(Partida p) {
        if(partidas.contains(p)){
            partidas.remove(p);
            p.setPersonaje(null);
        }
    }

    public Personaje(String nombre, Integer vidaInicial, Double velocidad, String descripcion, Juego juego) {
        this.nombre = nombre;
        this.vidaInicial = vidaInicial;
        this.velocidad =  BigDecimal.valueOf(velocidad);
        this.descripcion = descripcion;
        this.juego = juego;
    }
}
