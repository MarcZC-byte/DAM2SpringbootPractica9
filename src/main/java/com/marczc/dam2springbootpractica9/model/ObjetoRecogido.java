package com.marczc.dam2springbootpractica9.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@Table(name = "objeto_recogido")
@NoArgsConstructor
public class ObjetoRecogido {

    @EmbeddedId
    private ClaveCompuestaObjetoRecogido id = new ClaveCompuestaObjetoRecogido();

    @ManyToOne
    @MapsId("idObjeto")
    @JoinColumn(name = "objeto_id")
    private Objeto objeto;

    @ManyToOne
    @MapsId("idPartida")
    @JoinColumn(name = "partida_id")
    private Partida partida;

    @Column(name = "piso_recogido")
    private int pisoRecogido;

    @Column
    private int orden;

    public ObjetoRecogido(Objeto objeto, Partida partida, int pisoRecogido, int orden) {
        this.objeto = objeto;
        this.partida = partida;
        this.pisoRecogido = pisoRecogido;
        this.orden = orden;
    }
}