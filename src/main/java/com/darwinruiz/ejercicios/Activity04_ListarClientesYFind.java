package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente; // Asegúrate de importar tu entidad Cliente
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

/*
ENUNCIADO:
1) Lista todos los clientes ordenados por nombre (JPQL).
2) Toma el primero de la lista y búscalo con entityManager.find() por ID.
3) Imprime ambos resultados.
*/
public class Activity04_ListarClientesYFind {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            // 1) Lista todos los clientes ordenados por nombre
            List<Cliente> clientes = entityManager
                    .createQuery("SELECT c FROM Cliente c ORDER BY c.nombre", Cliente.class)
                    .getResultList();

            System.out.println("Clientes ordenados por nombre:");
            for (Cliente c : clientes) {
                System.out.println(c.getId() + " - " + c.getNombre() + " - " + c.getEmail());
            }

            // 2) Tomar el primero de la lista y buscarlo por ID con entityManager.find()
            if (!clientes.isEmpty()) {
                Cliente primerCliente = clientes.get(0);
                Cliente clienteEncontrado = entityManager.find(Cliente.class, primerCliente.getId());

                // 3) Imprimir ambos resultados
                System.out.println("\nPrimer cliente de la lista (JPQL):");
                System.out.println(primerCliente.getId() + " - " + primerCliente.getNombre() + " - " + primerCliente.getEmail());

                System.out.println("\nCliente obtenido con entityManager.find():");
                System.out.println(clienteEncontrado.getId() + " - " + clienteEncontrado.getNombre() + " - " + clienteEncontrado.getEmail());
            } else {
                System.out.println("No hay clientes en la base de datos.");
            }

        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
