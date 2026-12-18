package com.marczc.dam2springbootpractica9.test;

import com.marczc.dam2springbootpractica9.enums.Rareza;
import com.marczc.dam2springbootpractica9.enums.Tipo;
import com.marczc.dam2springbootpractica9.model.*;
import com.marczc.dam2springbootpractica9.repositories.Consultas;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class TestPractica9 {

    private static final Logger mylog = LoggerFactory.getLogger(TestPractica9.class);
    private final Consultas consultas;

    public TestPractica9(Consultas consultas) {
        this.consultas = consultas;
    }

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void ejecutar(){

        Juego juego1 = new Juego("Mi bombo", 2011, "Pixel Cripta Games", "El roguelike que popularizó el género: mazmorras generadas aleatoriamente bajo la casa del protagonista.");

        Objeto objeto1 = new Objeto("Iluminati",  Tipo.PASIVO, Rareza.RARA, 3, "Añade un contenedor de vida blindado que absorbe el primer golpe de cada sala.");

        Personaje personaje1 = new Personaje("Marc", 6, 1.0, "El personaje inicial. Estadísticas equilibradas, sin bonificaciones ni penalizaciones.", juego1);

        Partida partida1 = new Partida("ASDFGHS",  7, true, 1850, personaje1);

        ObjetoRecogido objReco1 = new ObjetoRecogido(objeto1, partida1,10,3);

        juego1.addPersonaje(personaje1);
        personaje1.addPartida(partida1);

        entityManager.persist(juego1);
        entityManager.persist(objeto1);
        entityManager.persist(objReco1);

        System.out.println("Consulta 1");
        for (Object[] fila : consultas.consultaUno()) {
            System.out.println("Personaje: "+ fila[0] + ", Semilla: " + fila[1] + ", Piso Alcanzado: " + fila[2]);
        }

        System.out.println("Consulta 2");
        System.out.println("AB12CD34");
        for (Object[] fila : consultas.consultaDos("AB12CD34")) {
            System.out.println("Semilla: "+ fila[0] + ", Nombre: " + fila[1] + ", Piso Recogido: " + fila[2] + ", Orden: " + fila[3]);
        }

        System.out.println("Consulta 3");
        for (Object[] fila : consultas.consultaTres()) {
            System.out.println("Nombre: " + fila[0] + ", Veces Recogido: " + fila[1]);
        }

        System.out.println("Consulta 4");
        for (Object[] fila : consultas.consultaCuatro()) {
            System.out.println("Nombre: " + fila[0] + ", Partidas Jugadas: " + fila[1]  + ", Partidas finalizadas: " + fila[2]);
        }


        System.out.println("Consulta 5");
        for (Object[] fila : consultas.consultaCinco()) {
            System.out.println("Objeto: " + fila[0] + ", Personaje: " + fila[1] + ", Piso Recogido: " + fila[2]);
        }

        System.out.println("Consulta 6");
        for (Object[] fila : consultas.consultaSeis()) {
            System.out.println("Juego: " + fila[0] + ", Partidas: " + fila[1]);
        }

    }
}
