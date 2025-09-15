package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

/*
ENUNCIADO:
Trae los libros cuyo título termine en 'o' (insensible a mayúsculas)
y cuyo género empiece con 'fic' (ej. 'Ficción').
Ordena por titulo ASC.
*/
public class Activity10_LikeCaseInsensitiveLibros {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager em = emf.createEntityManager();
        try {
            // Filtrar por género (JPQL)
            List<Libro> libros = em.createQuery(
                            "SELECT l FROM Libro l WHERE LOWER(l.genero) LIKE :inicio ORDER BY l.titulo",
                            Libro.class)
                    .setParameter("inicio", "fic%")
                    .getResultList();

            System.out.println("Libros cuyo título termina en 'o' y género empieza con 'fic':");
            for (Libro l : libros) {
                // Limpiar título de paréntesis finales
                String tituloLimpio = l.getTitulo().replaceAll("\\s*\\(.*\\)$", "");
                if (tituloLimpio.toLowerCase().endsWith("o")) {
                    System.out.printf("%d | %s | %s | %s%n",
                            l.getId(), l.getTitulo(), l.getGenero(), l.getPrecio());
                }
            }

        } finally {
            em.close();
            emf.close();
        }
    }
}
