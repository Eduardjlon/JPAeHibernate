package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Libro;  // Importar la entidad Libro
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;

/*
ENUNCIADO:
Elimina un libro buscándolo por título exacto con JPQL.
Restricciones:
- Usa getSingleResult() o maneja lista vacía.
- Transacción obligatoria.
*/
public class Activity03_EliminarLibroPorTitulo {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        String tituloABuscar = "Java Avanzado";

        try {
            entityManager.getTransaction().begin();

            try {
                Libro libro = entityManager.createQuery(
                                "SELECT l FROM Libro l WHERE l.titulo = :titulo", Libro.class)
                        .setParameter("titulo", tituloABuscar)
                        .getSingleResult();

                entityManager.remove(libro);
                System.out.println("Libro eliminado correctamente: " + libro.getId());
            } catch (NoResultException e) {
                System.out.println("No se encontró ningún libro con el título: " + tituloABuscar);
            }

            entityManager.getTransaction().commit();
        } catch (RuntimeException exception) {
            if (entityManager.getTransaction().isActive()) entityManager.getTransaction().rollback();
            throw exception;
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
