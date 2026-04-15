
import com.ipc1.control.estudicantes.models.GestorModelo;
import com.ipc1.control.estudicantes.views.GestorVista;
import controllers.GestorControlador;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author wichi
 */
public class Main {
    public static void main(String[] args) {
        // 1. Crear el Modelo (los datos)
        GestorModelo modelo = new GestorModelo();
 
        // 2. Crear la Vista (la ventana)
        GestorVista vista = new GestorVista();
 
        // 3. Crear el Controlador (conecta Modelo y Vista)
        GestorControlador controlador = new GestorControlador( modelo, vista );
 
        // 4. Mostrar la ventana
        vista.setVisible(true);
    }
    
}
