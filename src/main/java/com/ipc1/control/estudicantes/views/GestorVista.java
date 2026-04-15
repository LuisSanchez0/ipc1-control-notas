/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ipc1.control.estudicantes.views;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author wichi
 */
public class GestorVista extends JFrame {
 
    // --- Formulario de entrada ---
    private JTextField campoNombre;
    private JTextField campoNota;
    private JButton botonAgregar;
    private JButton botonEliminar;
    private JButton botonLimpiar;
 
    // --- Tabla para mostrar estudiantes ---
    private JTable tabla;
    private DefaultTableModel modeloTabla;
 
    // --- Panel de estadísticas ---
    private JLabel etiquetaPromedio;
    private JLabel etiquetaAprobados;
    private JLabel etiquetaReprobados;
    private JLabel etiquetaMaxima;
    private JLabel etiquetaMinima;
    private JLabel etiquetaTotal;
 
    public GestorVista() {
        // Configuración de la ventana principal
        setTitle("Gestor de Estudiantes - MVC");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
 
        // Usar BorderLayout como layout principal
        setLayout(new BorderLayout(10, 10));
 
        // Construir las 3 secciones de la ventana
        add(crearPanelFormulario(), BorderLayout.NORTH);
        add(crearPanelTabla(), BorderLayout.CENTER);
        add(crearPanelEstadisticas(), BorderLayout.SOUTH);
    }
 
    // -----------------------------------------------
    // Construcción de paneles (organización visual)
    // -----------------------------------------------
 
    // Panel superior: campos de texto y botones
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Agregar estudiante"));
 
        panel.add(new JLabel("Nombre:"));
        campoNombre = new JTextField(15);
        panel.add(campoNombre);
 
        panel.add(new JLabel("Nota (0-100):"));
        campoNota = new JTextField(5);
        panel.add(campoNota);
 
        botonAgregar = new JButton("Agregar");
        botonEliminar = new JButton("Eliminar");
        botonLimpiar = new JButton("Limpiar todo");
 
        panel.add(botonAgregar);
        panel.add(botonEliminar);
        panel.add(botonLimpiar);
 
        return panel;
    }
 
    // Panel central: tabla con scroll
    private JScrollPane crearPanelTabla() {
        // Definir columnas de la tabla
        String[] columnas = {"#", "Nombre", "Nota", "Estado"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            // Hacer que la tabla no sea editable directamente
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
 
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setFont(new Font("Arial", Font.PLAIN, 13));
        tabla.setRowHeight(25);
 
        // Ajustar ancho de la columna del número
        tabla.getColumnModel().getColumn(0).setPreferredWidth(40);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(250);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(80);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(100);
 
        // Envolver en JScrollPane para que tenga barra de desplazamiento
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Lista de estudiantes"));
        return scroll;
    }
 
    // Panel inferior: estadísticas
    private JPanel crearPanelEstadisticas() {
        JPanel panel = new JPanel(new GridLayout(1, 6, 10, 0));
        panel.setBorder(BorderFactory.createTitledBorder("Estadisticas"));
 
        etiquetaTotal = new JLabel("Total: 0");
        etiquetaPromedio = new JLabel("Promedio: 0.0");
        etiquetaAprobados = new JLabel("Aprobados: 0");
        etiquetaReprobados = new JLabel("Reprobados: 0");
        etiquetaMaxima = new JLabel("Maxima: 0.0");
        etiquetaMinima = new JLabel("Minima: 0.0");
 
        panel.add(etiquetaTotal);
        panel.add(etiquetaPromedio);
        panel.add(etiquetaAprobados);
        panel.add(etiquetaReprobados);
        panel.add(etiquetaMaxima);
        panel.add(etiquetaMinima);
 
        return panel;
    }
 
    // -----------------------------------------------
    // Métodos para que el Controlador lea los datos
    // -----------------------------------------------
 
    // Leer lo que el usuario escribió en el campo nombre
    public String getNombreIngresado() {
        return campoNombre.getText().trim();
    }
 
    // Leer lo que el usuario escribió en el campo nota
    public String getNotaIngresada() {
        return campoNota.getText().trim();
    }
 
    // Obtener qué fila está seleccionada en la tabla (-1 si ninguna)
    public int getFilaSeleccionada() {
        return tabla.getSelectedRow();
    }
 
    // Limpiar los campos de texto después de agregar
    public void limpiarCampos() {
        campoNombre.setText("");
        campoNota.setText("");
        campoNombre.requestFocus(); // Poner el cursor en nombre
    }
 
    // -----------------------------------------------
    // Métodos para que el Controlador actualice la Vista
    // -----------------------------------------------
 
    // Agregar una fila a la tabla
    public void agregarFilaTabla(int numero, String nombre, double nota, String estado) {
        Object[] fila = {numero, nombre, nota, estado};
        modeloTabla.addRow(fila);
    }
 
    // Eliminar todas las filas de la tabla (para redibujar)
    public void limpiarTabla() {
        modeloTabla.setRowCount(0);
    }
 
    // Actualizar las etiquetas de estadísticas
    public void actualizarEstadisticas(int total, double promedio, int aprobados,
                                       int reprobados, double maxima, double minima) {
        etiquetaTotal.setText("Total: " + total);
        etiquetaPromedio.setText(String.format("Promedio: %.1f", promedio));
        etiquetaAprobados.setText("Aprobados: " + aprobados);
        etiquetaReprobados.setText("Reprobados: " + reprobados);
        etiquetaMaxima.setText(String.format("Maxima: %.1f", maxima));
        etiquetaMinima.setText(String.format("Minima: %.1f", minima));
    }
 
    // Mostrar un mensaje de error (usamos JOptionPane)
    public void mostrarError(String mensaje) {
        javax.swing.JOptionPane.showMessageDialog(this, mensaje,
            "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
    }
 
    // Mostrar un mensaje de confirmación
    public boolean mostrarConfirmacion(String mensaje) {
        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this, mensaje,
            "Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
        return respuesta == javax.swing.JOptionPane.YES_OPTION;
    }
 
    // -----------------------------------------------
    // Métodos para registrar listeners del Controlador
    // -----------------------------------------------
 
    public void agregarListenerAgregar(ActionListener listener) {
        botonAgregar.addActionListener(listener);
    }
 
    public void agregarListenerEliminar(ActionListener listener) {
        botonEliminar.addActionListener(listener);
    }
 
    public void agregarListenerLimpiar(ActionListener listener) {
        botonLimpiar.addActionListener(listener);
    }
}