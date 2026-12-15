package com.marczc.dam2springbootpractica9.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class ClaveCompuestaObjetoRecogido {
    private int idObjeto;
    private int idPartida;
}
