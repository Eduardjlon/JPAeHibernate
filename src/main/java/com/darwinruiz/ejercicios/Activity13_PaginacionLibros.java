package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import com.darwinruiz.models.Libro;
import java.util.List;

/*
ENUNCIADO:
Imprime libros paginando de 5 en 5, recorriendo todas las páginas.
Ordena por id ASC.
*/
public class Activity13_PaginacionLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        int pageSize = 5; // tamaño de página
        int pageNumber = 0; // página inicial

        try {
            while (true) {
                List<Libro> libros = entityManager.createQuery(
                                "SELECT l FROM Libro l ORDER BY l.id ASC", Libro.class)
                        .setFirstResult(pageNumber * pageSize)
                        .setMaxResults(pageSize)
                        .getResultList();

                if (libros.isEmpty()) {
                    break; // terminamos si no hay más resultados
                }

                System.out.println("Página " + (pageNumber + 1) + ":");
                libros.forEach(System.out::println);
                System.out.println();

                pageNumber++;
            }
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
