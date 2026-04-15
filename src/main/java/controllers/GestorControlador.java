/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.ipc1.control.estudicantes.models.Estudiante;
import com.ipc1.control.estudicantes.models.GestorModelo;
import com.ipc1.control.estudicantes.views.GestorVista;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 *
 * @author wichi
 */

 
// ============================================
// CONTROLADOR — El intermediario entre Modelo y Vista
// Aquí se valida la entrada del usuario
// Se modifican los datos del Modelo
// Y se le dice a la Vista qué mostrar
// ============================================
public class GestorControlador {
 
    private GestorModelo modelo;
    private GestorVista vista;
 
    public GestorControlador( GestorModelo modelo, GestorVista vista ) {
        this.modelo = modelo;
        this.vista = vista;
 
        // Conectar los botones de la Vista con los listeners del Controlador
        this.vista.agregarListenerAgregar(new ListenerAgregar());
        this.vista.agregarListenerEliminar(new ListenerEliminar());
        this.vista.agregarListenerLimpiar(new ListenerLimpiar());
    }
 
    // -----------------------------------------------
    // Método auxiliar: refrescar toda la Vista
    // Se llama después de cualquier cambio en el Modelo
    // -----------------------------------------------
    private void refrescarVista() {
        // 1. Limpiar la tabla actual
        vista.limpiarTabla();
 
        // 2. Volver a llenar la tabla con los datos del Modelo
        List<Estudiante> lista = modelo.obtenerTodos();
        for (int i = 0; i < lista.size(); i++) {
            Estudiante est = lista.get(i);
 
            // Determinar si aprobó o reprobó
            String estado = est.getNota() >= 61 ? "Aprobado" : "Reprobado";
 
            // Agregar la fila (número empieza en 1)
            vista.agregarFilaTabla(i + 1, est.getNombre(), est.getNota(), estado);
        }
 
        // 3. Actualizar las estadísticas con datos del Modelo
        vista.actualizarEstadisticas(
            modelo.getCantidad(),
            modelo.calcularPromedio(),
            modelo.contarAprobados(),
            modelo.contarReprobados(),
            modelo.obtenerNotaMaxima(),
            modelo.obtenerNotaMinima()
        );
    }
 
    // -----------------------------------------------
    // Clases internas — Cada una maneja un evento
    // -----------------------------------------------
 
    // Listener para el botón "Agregar"
    class ListenerAgregar implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Leer lo que el usuario escribió en la Vista
            String nombre = vista.getNombreIngresado();
            String notaTexto = vista.getNotaIngresada();
 
            // Validación: el nombre no puede estar vacío
            if (nombre.isEmpty()) {
                vista.mostrarError("El nombre no puede estar vacio.");
                return; // Salir sin hacer nada
            }
 
            // Validación: la nota debe ser un número válido
            double nota;
            try {
                nota = Double.parseDouble(notaTexto);
            } catch (NumberFormatException ex) {
                vista.mostrarError("La nota debe ser un numero valido.");
                return;
            }
 
            // Validación: la nota debe estar entre 0 y 100
            if (nota < 0 || nota > 100) {
                vista.mostrarError("La nota debe estar entre 0 y 100.");
                return;
            }
 
            // Todo válido: agregar al Modelo
            modelo.agregarEstudiante(nombre, nota);
 
            // Limpiar los campos de texto
            vista.limpiarCampos();
 
            // Refrescar la Vista con los nuevos datos
            refrescarVista();
        }
    }
 
    // Listener para el botón "Eliminar"
    class ListenerEliminar implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Ver qué fila seleccionó el usuario
            int fila = vista.getFilaSeleccionada();
 
            // Si no hay fila seleccionada, avisar
            if (fila == -1) {
                vista.mostrarError("Seleccione un estudiante de la tabla.");
                return;
            }
 
            // Pedir confirmación antes de eliminar
            Estudiante est = modelo.obtenerEstudiante(fila);
            boolean confirmo = vista.mostrarConfirmacion(
                "¿Eliminar a " + est.getNombre() + "?"
            );
 
            if (confirmo) {
                // Eliminar del Modelo
                modelo.eliminarEstudiante(fila);
 
                // Refrescar la Vista
                refrescarVista();
            }
        }
    }
 
    // Listener para el botón "Limpiar todo"
    class ListenerLimpiar implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Si no hay estudiantes, no hacer nada
            if (modelo.getCantidad() == 0) {
                vista.mostrarError("No hay estudiantes para eliminar.");
                return;
            }
 
            // Pedir confirmación
            boolean confirmo = vista.mostrarConfirmacion(
                "¿Eliminar TODOS los estudiantes?"
            );
 
            if (confirmo) {
                // Eliminar todos del Modelo (de atrás hacia adelante)
                while (modelo.getCantidad() > 0) {
                    modelo.eliminarEstudiante(0);
                }
 
                // Refrescar la Vista
                refrescarVista();
            }
        }
    }
}
