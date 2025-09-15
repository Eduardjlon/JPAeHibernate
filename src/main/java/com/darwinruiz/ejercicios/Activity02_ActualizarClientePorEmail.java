package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.NoResultException;

/*
ENUNCIADO:
Usa la NamedQuery "Cliente.buscarPorEmail" para encontrar un cliente por email
y actualizar su nombre y ciudad.
Restricciones:
- Maneja transacción.
- Si no encuentra, muestra un mensaje.
*/
public class Activity02_ActualizarClientePorEmail {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            entityManager.getTransaction().begin();

            // Email que queremos buscar y actualizar
            String emailBuscado = "ana.lopez@mail.com";

            try {
                Cliente cliente = entityManager.createNamedQuery("Cliente.buscarPorEmail", Cliente.class)
                        .setParameter("email", emailBuscado)
                        .getSingleResult();

                // Modificar campos
                cliente.setNombre("Ana López Actualizada");
                cliente.setCiudad("Ciudad Nueva");

                // Guardar cambios
                entityManager.merge(cliente);
                System.out.println("Cliente actualizado correctamente: " + cliente.getId());

            } catch (NoResultException ex) {
                System.out.println("No se encontró un cliente con el email: " + emailBuscado);
            }

            entityManager.getTransaction().commit();

        } catch (RuntimeException exception) {
            if (entityManager.getTransaction().isActive())
                entityManager.getTransaction().rollback();
            throw exception;
        } finally {
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
