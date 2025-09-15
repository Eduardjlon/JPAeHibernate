package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import java.util.List;

/*
ENUNCIADO:
Agrupa libros por género y muestra:
- COUNT(*), AVG(precio), SUM(stock)
Ordena por género ASC.
*/
public class Activity06_AgruparLibrosPorGenero {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // JPQL: agrupar por género
            String jpql = "SELECT l.genero, COUNT(l), AVG(l.precio), SUM(l.stock) " +
                    "FROM Libro l " +
                    "GROUP BY l.genero " +
                    "ORDER BY l.genero";

            Query query = entityManager.createQuery(jpql);
            List<Object[]> resultados = query.getResultList();

            System.out.println("Estadísticas de libros por género:");
            for (Object[] fila : resultados) {
                String genero = (String) fila[0];
                Long cantidad = (Long) fila[1];
                Double precioPromedio = (Double) fila[2];
                Long stockTotal = (Long) fila[3];

                System.out.printf("Género: %s | Cantidad: %d | Precio promedio: %.2f | Stock total: %d%n",
                        genero, cantidad, precioPromedio, stockTotal);
            }
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
