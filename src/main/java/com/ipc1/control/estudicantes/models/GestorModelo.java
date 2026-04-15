/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ipc1.control.estudicantes.models;

/**
 *
 * @author wichi
 */
import java.util.ArrayList;
import java.util.List;

// ============================================
// MODELO — Maneja los datos y la lógica de negocio
// No sabe nada de la interfaz gráfica
// ============================================
public class GestorModelo {

    // Lista donde se guardan todos los estudiantes
    private List<Estudiante> estudiantes;

    public GestorModelo() {
        this.estudiantes = new ArrayList<>();
    }

    // Agregar un estudiante a la lista
    public void agregarEstudiante(String nombre, double nota) {
        Estudiante nuevo = new Estudiante(nombre, nota);
        estudiantes.add(nuevo);
    }

    // Eliminar un estudiante por su posición en la lista
    public void eliminarEstudiante(int indice) {
        if (indice >= 0 && indice < estudiantes.size()) {
            estudiantes.remove(indice);
        }
    }

    // Obtener un estudiante por su posición
    public Estudiante obtenerEstudiante(int indice) {
        return estudiantes.get(indice);
    }

    // Obtener la lista completa (copia para proteger los datos)
    public List<Estudiante> obtenerTodos() {
        return new ArrayList<>(estudiantes);
    }

    // Cuántos estudiantes hay
    public int getCantidad() {
        return estudiantes.size();
    }

    // Lógica de negocio: calcular el promedio general
    public double calcularPromedio() {
        if (estudiantes.isEmpty()) {
            return 0.0;
        }

        double suma = 0.0;
        for (Estudiante est : estudiantes) {
            suma = suma + est.getNota();
        }

        return suma / estudiantes.size();
    }

    // Lógica de negocio: contar cuántos aprobaron (nota >= 61)
    public int contarAprobados() {
        int aprobados = 0;
        for (Estudiante est : estudiantes) {
            if (est.getNota() >= 61) {
                aprobados++;
            }
        }
        return aprobados;
    }

    // Lógica de negocio: contar cuántos reprobaron (nota < 61)
    public int contarReprobados() {
        int reprobados = 0;
        for (Estudiante est : estudiantes) {
            if (est.getNota() < 61) {
                reprobados++;
            }
        }
        return reprobados;
    }

    // Lógica de negocio: encontrar la nota más alta
    public double obtenerNotaMaxima() {
        if (estudiantes.isEmpty()) {
            return 0.0;
        }

        double maxima = estudiantes.get(0).getNota();
        for (Estudiante est : estudiantes) {
            if (est.getNota() > maxima) {
                maxima = est.getNota();
            }
        }
        return maxima;
    }

    // Lógica de negocio: encontrar la nota más baja
    public double obtenerNotaMinima() {
        if (estudiantes.isEmpty()) {
            return 0.0;
        }

        double minima = estudiantes.get(0).getNota();
        for (Estudiante est : estudiantes) {
            if (est.getNota() < minima) {
                minima = est.getNota();
            }
        }
        return minima;
    }
}
