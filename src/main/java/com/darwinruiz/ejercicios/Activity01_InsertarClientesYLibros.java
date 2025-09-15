package com.darwinruiz.ejercicios;

import com.darwinruiz.models.Cliente;
import com.darwinruiz.models.Libro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.math.BigDecimal;
import java.time.LocalDate;

/*
ENUNCIADO:
1) Inserta al menos 3 clientes y 3 libros con datos realistas.
2) Varía fechas (fechaRegistro y fechaPublicacion), genera 1 libro con descripcion = NULL y 1 con stock = 0.
3) Imprime los IDs generados.
Restricciones:
- Usa tipos explícitos (sin var).
- Maneja transacción (begin/commit/rollback).
*/
public class Activity01_InsertarClientesYLibros {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("JPQLExercisesPU");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            entityManager.getTransaction().begin();

            // ---------- Crear clientes ----------
            Cliente cliente1 = new Cliente();
            cliente1.setNombre("Ana López");
            cliente1.setEmail("ana.lopez@mail.com");
            cliente1.setCiudad("Guatemala");
            cliente1.setEdad(28);
            cliente1.setActivo(true);
            cliente1.setFechaRegistro(LocalDate.of(2025, 1, 15));
            entityManager.persist(cliente1);

            Cliente cliente2 = new Cliente();
            cliente2.setNombre("Carlos Pérez");
            cliente2.setEmail("carlos.perez@mail.com");
            cliente2.setCiudad("Quetzaltenango");
            cliente2.setEdad(35);
            cliente2.setActivo(true);
            cliente2.setFechaRegistro(LocalDate.of(2025, 3, 10));
            entityManager.persist(cliente2);

            Cliente cliente3 = new Cliente();
            cliente3.setNombre("Lucía Méndez");
            cliente3.setEmail("lucia.mendez@mail.com");
            cliente3.setCiudad("Antigua");
            cliente3.setEdad(22);
            cliente3.setActivo(true);
            cliente3.setFechaRegistro(LocalDate.of(2025, 5, 5));
            entityManager.persist(cliente3);

            // ---------- Crear libros ----------
            Libro libro1 = new Libro();
            libro1.setTitulo("Java Avanzado");
            libro1.setAutorNombre("José Godoy");
            libro1.setGenero("Programación");
            libro1.setPrecio(new BigDecimal("250.50"));
            libro1.setStock(10);
            libro1.setActivo(true);
            libro1.setFechaPublicacion(LocalDate.of(2024, 11, 20));
            libro1.setDescripcion("Libro completo de Java para desarrolladores avanzados.");
            entityManager.persist(libro1);

            Libro libro2 = new Libro();
            libro2.setTitulo("Historia de Guatemala");
            libro2.setAutorNombre("María López");
            libro2.setGenero("Historia");
            libro2.setPrecio(new BigDecimal("150.00"));
            libro2.setStock(0); // stock = 0
            libro2.setActivo(true);
            libro2.setFechaPublicacion(LocalDate.of(2023, 7, 10));
            libro2.setDescripcion("Libro sobre la historia de Guatemala.");
            entityManager.persist(libro2);

            Libro libro3 = new Libro();
            libro3.setTitulo("Cocina Saludable");
            libro3.setAutorNombre("Ana Torres");
            libro3.setGenero("Gastronomía");
            libro3.setPrecio(new BigDecimal("200.00"));
            libro3.setStock(5);
            libro3.setActivo(true);
            libro3.setFechaPublicacion(LocalDate.of(2025, 2, 18));
            libro3.setDescripcion(null); // descripción NULL
            entityManager.persist(libro3);

            entityManager.getTransaction().commit();

            // ---------- Imprimir IDs ----------
            System.out.println("IDs de clientes insertados:");
            System.out.println("Cliente 1: " + cliente1.getId());
            System.out.println("Cliente 2: " + cliente2.getId());
            System.out.println("Cliente 3: " + cliente3.getId());

            System.out.println("IDs de libros insertados:");
            System.out.println("Libro 1: " + libro1.getId());
            System.out.println("Libro 2: " + libro2.getId());
            System.out.println("Libro 3: " + libro3.getId());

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
