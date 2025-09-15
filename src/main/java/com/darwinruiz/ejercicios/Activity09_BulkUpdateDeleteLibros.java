package com.darwinruiz.ejercicios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/*
ENUNCIADO:
1) Bulk UPDATE: poner activo = FALSE donde stock = 0.
2) Bulk DELETE: eliminar libros con precio < 100.
Imprime cantidades afectadas.
*/
public class Activity09_BulkUpdateDeleteLibros {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // Bulk UPDATE: activo = FALSE donde stock = 0
            int updatedCount = em.createQuery("UPDATE Libro l SET l.activo = FALSE WHERE l.stock = 0")
                    .executeUpdate();
            System.out.println("Libros actualizados (activo = FALSE): " + updatedCount);

            // Bulk DELETE: eliminar libros con precio < 100
            int deletedCount = em.createQuery("DELETE FROM Libro l WHERE l.precio < 100")
                    .executeUpdate();
            System.out.println("Libros eliminados (precio < 100): " + deletedCount);

            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
            emf.close();
        }
    }
}
