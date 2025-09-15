package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import java.util.List;

/*
ENUNCIADO:
Selecciona titulo y una descripcion segura usando COALESCE(descripcion, 'Sin descripción').
Imprime "Titulo | DescripcionSegura".
*/
public class Activity15_CoalesceDescripcionLibro {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // Consulta JPQL con COALESCE
            Query query = entityManager.createQuery(
                    "SELECT l.titulo, COALESCE(l.descripcion, 'Sin descripción') FROM Libro l ORDER BY l.titulo"
            );

            // Obtener resultados
            List<Object[]> resultados = query.getResultList();

            // Imprimir resultados
            for (Object[] fila : resultados) {
                String titulo = (String) fila[0];
                String descripcionSegura = (String) fila[1];
                System.out.println(titulo + " | " + descripcionSegura);
            }

        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
