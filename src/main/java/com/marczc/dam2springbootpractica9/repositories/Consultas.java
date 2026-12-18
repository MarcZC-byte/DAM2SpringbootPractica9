package com.marczc.dam2springbootpractica9.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class Consultas {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Object[]> consultaUno() {
        return entityManager
                .createQuery(
                        "SELECT pj.nombre, p.semilla, p.pisoAlcanzado " +
                                "FROM Partida p " +
                                "JOIN p.personaje pj ",
                        Object[].class)
                .getResultList();
    }

    public List<Object[]> consultaDos(String seed){
        return entityManager
                .createQuery(
                        "SELECT p.semilla, o.nombre, or.pisoRecogido, or.orden " +
                                "FROM ObjetoRecogido or " +
                                "JOIN or.objeto o " +
                                "JOIN or.partida p " +
                                "WHERE p.semilla = :seed " +
                                "ORDER BY p.semilla, or.orden",
                        Object[].class
                ).setParameter("seed",seed)
                .getResultList();
    }

    public List<Object[]> consultaTres(){
        return entityManager
                .createQuery(
                        "SELECT o.nombre, COUNT(o.nombre) as recogido " +
                                "FROM ObjetoRecogido or " +
                                "JOIN or.objeto o " +
                                "GROUP BY o.id " +
                                "ORDER BY recogido DESC",
                        Object[].class
                ).getResultList();
    }

    public List<Object[]> consultaCuatro(){
        return entityManager
                .createQuery(
                        "SELECT pj.nombre, COUNT(p.semilla), " +
                                "COUNT(CASE WHEN p.finalizada = true THEN 1 END) " +
                                "FROM Partida p " +
                                "JOIN p.personaje pj " +
                                "GROUP BY pj.id ",
                        Object[].class
                ).getResultList();
    }

    public List<Object[]> consultaCinco(){
        return entityManager
                .createQuery(
                        "SELECT o.nombre, o.rareza ,pj.nombre, or.pisoRecogido " +
                                "FROM ObjetoRecogido or " +
                                "JOIN or.partida p " +
                                "JOIN p.personaje pj " +
                                "JOIN or.objeto o " +
                                "WHERE p.finalizada = true AND o.rareza = UNICA",
                        Object[].class
                ).getResultList();
    }

    public List<Object[]> consultaSeis(){
        return entityManager
                .createQuery(
                        "SELECT j.titulo, COUNT(pj.id) as total " +
                                "FROM Juego j " +
                                "JOIN j.personajes pj " +
                                "GROUP BY j.titulo " +
                                "ORDER BY total DESC",
                        Object[].class
                ).getResultList();
    }

}
