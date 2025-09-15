package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;
import java.util.List;

/*
ENUNCIADO:
Listar libros publicados entre dos fechas (inclusive) con BETWEEN sobre fechaPublicacion.
Ordena por fechaPublicacion DESC.
Sugerencia: usa LocalDate.now().minusDays(...) para variar.
*/
public class Activity12_RangoFechasPublicacionLibros {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager em = emf.createEntityManager();
        try {
            LocalDate inicio = LocalDate.now().minusDays(10);
            LocalDate fin = LocalDate.now();

            List<Libro> libros = em.createQuery(
                            "SELECT l FROM Libro l WHERE l.fechaPublicacion BETWEEN :inicio AND :fin ORDER BY l.fechaPublicacion DESC",
                            Libro.class)
                    .setParameter("inicio", inicio)
                    .setParameter("fin", fin)
                    .getResultList();

            System.out.println("Libros publicados entre " + inicio + " y " + fin + ":");
            for (Libro l : libros) {
                System.out.printf("%d | %s | %s | %s%n",
                        l.getId(), l.getTitulo(), l.getGenero(), l.getFechaPublicacion());
            }

        } finally {
            em.close();
            emf.close();
        }
    }
}
