# Gestor de Estudiantes — Java Swing con MVC
 
Aplicación de escritorio que permite gestionar estudiantes y sus notas, construida con Java Swing siguiendo el patrón de arquitectura Modelo-Vista-Controlador (MVC).
 
El objetivo principal es servir como material didáctico para comprender cómo se separan las responsabilidades en una aplicación con interfaz gráfica.
 
---
 
## ¿Qué hace la aplicación?
 
- Agregar estudiantes con nombre y nota (0 a 100).
- Eliminar estudiantes seleccionados de la tabla.
- Limpiar toda la lista con confirmación.
- Validar datos de entrada (nombre vacío, nota no numérica, nota fuera de rango).
- Calcular estadísticas en tiempo real: promedio general, cantidad de aprobados y reprobados, nota máxima y nota mínima.
- Mostrar el estado de cada estudiante como "Aprobado" (nota >= 61) o "Reprobado" (nota < 61).
---
 
## Estructura del proyecto
 
```
GestorEstudiantesMVC/
├── Main.java                → Punto de entrada, ensambla las 3 capas
├── Estudiante.java          → Clase que representa un estudiante (nombre + nota)
├── GestorModelo.java        → MODELO: datos y lógica de negocio
├── GestorVista.java         → VISTA: interfaz gráfica (Swing)
├── GestorControlador.java   → CONTROLADOR: conecta Modelo con Vista
└── README.md
```
 
---
 
## Patrón MVC explicado con este proyecto
 
### Modelo (`GestorModelo.java`)
 
Maneja los datos y la lógica de negocio. No sabe que existe una ventana, una tabla o un botón. Solo trabaja con la lista de estudiantes y realiza cálculos.
 
Responsabilidades:
- Almacenar la lista de estudiantes.
- Agregar y eliminar estudiantes.
- Calcular promedio, contar aprobados/reprobados, obtener nota máxima y mínima.
### Vista (`GestorVista.java`)
 
Es la interfaz gráfica. Solo muestra datos y expone métodos para que el Controlador pueda leer lo que el usuario escribió y actualizar lo que se muestra en pantalla. No contiene lógica de negocio.
 
Responsabilidades:
- Mostrar la ventana con el formulario, la tabla y las estadísticas.
- Exponer métodos como `getNombreIngresado()`, `actualizarEstadisticas()`, `mostrarError()`.
- Permitir que el Controlador registre listeners en los botones.
### Controlador (`GestorControlador.java`)
 
Es el intermediario. Escucha los eventos de la Vista, valida la entrada del usuario, modifica el Modelo y luego le dice a la Vista qué mostrar.
 
Responsabilidades:
- Registrar `ActionListener` en cada botón de la Vista.
- Validar datos antes de enviarlos al Modelo.
- Llamar a `refrescarVista()` después de cada cambio para mantener la Vista sincronizada con el Modelo.
### Flujo de un clic en "Agregar"
 
```
1. El usuario escribe "Ana" y "85" y presiona Agregar
2. Swing dispara actionPerformed() en ListenerAgregar
3. El Controlador lee los campos de la Vista
4. El Controlador valida los datos
5. Si son válidos → modelo.agregarEstudiante("Ana", 85)
6. El Controlador llama refrescarVista()
7. refrescarVista() limpia la tabla y la reconstruye leyendo el Modelo
8. Las estadísticas se recalculan desde el Modelo
```
 
---
 
## Requisitos
 
- Java JDK 8 o superior.
- No se necesitan dependencias externas (solo Java SE y Swing).
---
 
## Cómo compilar y ejecutar
 
Desde la terminal, ubicarse dentro de la carpeta del proyecto:
 
```bash
# Compilar todos los archivos
javac *.java
 
# Ejecutar
java Main
```
 
---
 
## Conceptos de POO aplicados
 
| Concepto | Dónde se aplica |
|---|---|
| Encapsulamiento | Atributos `private` con getters/setters en `Estudiante` y `GestorModelo` |
| Clases internas | `ListenerAgregar`, `ListenerEliminar`, `ListenerLimpiar` dentro del Controlador |
| Interfaces | Cada listener implementa `ActionListener` de Swing |
| Polimorfismo | `addActionListener()` acepta cualquier objeto que implemente `ActionListener` |
| Composición | El Controlador tiene referencias al Modelo y a la Vista |
| ArrayList | El Modelo usa `ArrayList<Estudiante>` para almacenar los datos |
 
---
