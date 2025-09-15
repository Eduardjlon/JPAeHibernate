package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;

/*
ENUNCIADO:
Usa la NamedQuery "Cliente.buscarPorEmail" para buscar un cliente por correo.
Imprime el resultado o un mensaje si no existe.
*/
public class Activity08_BuscarClienteNamedQuery {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager em = emf.createEntityManager();

        try {
            String emailBuscado = "adriana.orantes@mail.com"; // Cambia por el correo a buscar
            Cliente cliente = null;

            try {
                cliente = em.createNamedQuery("Cliente.buscarPorEmail", Cliente.class)
                        .setParameter("email", emailBuscado)
                        .getSingleResult();
                System.out.println("Cliente encontrado: " + cliente.getId() + " | " + cliente.getNombre() + " | " + cliente.getEmail());
            } catch (NoResultException e) {
                System.out.println("No se encontró ningún cliente con el correo: " + emailBuscado);
            }

        } finally {
            em.close();
            emf.close();
        }
    }
}
