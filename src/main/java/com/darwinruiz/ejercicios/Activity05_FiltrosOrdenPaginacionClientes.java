package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;

/*
ENUNCIADO:
Consulta clientes cuyo nombre contenga 'a' (case-insensitive),
ordena por ciudad ASC, y devuelve la página 2 (tamaño 3).
Imprime los resultados.
*/
public class Activity05_FiltrosOrdenPaginacionClientes {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            // JPQL con filtro case-insensitive y ordenamiento por ciudad
            TypedQuery<Cliente> query = entityManager.createQuery(
                    "SELECT c FROM Cliente c WHERE LOWER(c.nombre) LIKE :patron ORDER BY c.ciudad ASC",
                    Cliente.class
            );
            query.setParameter("patron", "%a%"); // Contiene 'a' sin importar mayúsculas/minúsculas

            // Paginación: página 2 de tamaño 3
            query.setFirstResult(3); // empieza desde el 4to registro (0-based)
            query.setMaxResults(3);  // máximo 3 registros

            List<Cliente> clientes = query.getResultList();

            System.out.println("Clientes página 2 (tamaño 3) cuyo nombre contiene 'a':");
            for (Cliente c : clientes) {
                System.out.printf("%d - %s - %s - %s%n", c.getId(), c.getNombre(), c.getCiudad(), c.getEmail());
            }

        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
