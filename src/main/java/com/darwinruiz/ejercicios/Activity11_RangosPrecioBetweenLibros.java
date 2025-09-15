package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.math.BigDecimal;
import java.util.List;

/*
ENUNCIADO:
Consulta libros con precio entre 150 y 800 (inclusive) usando BETWEEN.
Ordena por precio ASC e imprime.
*/
public class Activity11_RangosPrecioBetweenLibros {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager em = emf.createEntityManager();
        try {
            List<Libro> libros = em.createQuery(
                            "SELECT l FROM Libro l WHERE l.precio BETWEEN :min AND :max ORDER BY l.precio ASC",
                            Libro.class)
                    .setParameter("min", new BigDecimal("150"))
                    .setParameter("max", new BigDecimal("800"))
                    .getResultList();

            System.out.println("Libros con precio entre 150 y 800:");
            for (Libro l : libros) {
                System.out.printf("%d | %s | %s | %s%n",
                        l.getId(), l.getTitulo(), l.getGenero(), l.getPrecio());
            }

        } finally {
            em.close();
            emf.close();
        }
    }
}
