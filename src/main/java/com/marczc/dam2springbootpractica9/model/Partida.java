package com.marczc.dam2springbootpractica9.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@Table(name = "partida")
public class Partida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 20, nullable = false, unique = true)
    private String semilla;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime fecha;

    @Column(nullable = false, name = "piso_alcanzado")
    private Integer pisoAlcanzado = 1;

    @Column(nullable = false)
    private boolean finalizada = false;

    @Column(nullable = false, name = "duracion_segundos")
    private Integer duracionSegundos = null;

    @ManyToOne
    @JoinColumn(
            name = "personaje_id",
            foreignKey = @ForeignKey(name = "FK_PARTIDA_PJ")
    )
    private Personaje personaje;

    @ToString.Exclude
    @OneToMany(
            mappedBy = "partida",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY
    )
    private List<ObjetoRecogido> objetos = new ArrayList<>();

    public Partida(String semilla, Integer pisoAlcanzado, boolean finalizada, Integer duracionSegundos, Personaje personaje) {
        this.semilla = semilla;
        this.pisoAlcanzado = pisoAlcanzado;
        this.finalizada = finalizada;
        this.duracionSegundos = duracionSegundos;
        this.personaje = personaje;
    }
}
