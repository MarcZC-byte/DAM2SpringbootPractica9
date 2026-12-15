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
                        "SELECT c.titulo " +
                                "FROM Juego c ",
                        Object[].class)
                .getResultList();    }

}
