package interfaz;

import java.io.IOException;
import javax.swing.JOptionPane;

import modelo.*;
import logica.GestorArchivoPacientes;
import logica.Validador;
import logica.ColaPrioridad;
import logica.GestorTurnos;
import logica.GrafoHospital;

public class MenuHospital {

    // Árbol, Cola, Gestor de Turnos y Grafo
    private ArbolPacientes arbol = new ArbolPacientes();
    private ColaPrioridad cola = new ColaPrioridad();
    private GestorTurnos gestorTurnos = new GestorTurnos(cola);
    private GrafoHospital grafo = new GrafoHospital();

    // Constructor -> carga los pacientes desde el archivo
    public MenuHospital() throws IOException {
        GestorArchivoPacientes.cargarDesdeArchivo(arbol);
    }
    
    // MENU PRINCIPAL
    public void mostrar() throws IOException {
        int opcion;
        
        do {
            String menu = 
                    "========== SISTEMA DE GESTION HOSPITALARIA ==========\n\n" +
                    "1. Gestion de Pacientes\n" +
                    "2. Gestion de Turnos (Cola de Prioridad)\n" +
                    "3. Sistema de Rutas del Hospital\n" +
                    "4. Ayuda del Sistema\n" +
                    "5. Guardar y Salir\n\n" +
                    "Seleccione una opcion:";

            String input = JOptionPane.showInputDialog(null, menu);
            
            if (input == null) {
                opcion = 5; 
            } else if (input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un numero.");
                continue;
            } else if (!input.matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "Solo se permiten numeros.");
                continue;
            } else {
                opcion = Integer.parseInt(input);
            }
            
            switch (opcion) {
                case 1 -> menuPacientes();
                case 2 -> menuTurnos();
                case 3 -> menuGrafo();
                case 4 -> mostrarAyudaGeneral();
                case 5 -> {
                    salir(); 
                    return; 
                }
                default -> JOptionPane.showMessageDialog(null, "Opcion invalida");
            }
        } while (true);
    }
    
    // SUBMENU PACIENTES
    private void menuPacientes() {
        int opcion;
        
        do {
            String menu = 
                    "========== GESTION DE PACIENTES ==========\n\n" +
                    "1. Registrar Paciente\n" +
                    "2. Buscar Paciente por Cedula\n" +
                    "3. Buscar Paciente por Nombre\n" +
                    "4. Eliminar Paciente por Cedula\n" +
                    "5. Listar todos los Pacientes\n" +
                    "6. Ayuda\n" +
                    "7. Volver al Menu Principal\n\n" +
                    "Seleccione una opcion:";

            String input = JOptionPane.showInputDialog(null, menu);
            
            if (input == null) return;
            else if (input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un numero.");
                continue;
            } else if (!input.matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "Solo se permiten numeros.");
                continue;
            } else {
                opcion = Integer.parseInt(input);
            }

            switch (opcion) {
                case 1 -> insertarPaciente();
                case 2 -> buscarPorCedula();
                case 3 -> buscarPorNombre();
                case 4 -> eliminarPacienteUI();
                case 5 -> listarPacientes();
                case 6 -> mostrarAyudaPacientes();
                case 7 -> {
                    return;
                }
                default -> JOptionPane.showMessageDialog(null, "Opcion invalida");
            }
        } while (true);
    }
    
    // SUBMENU TURNOS
    private void menuTurnos() throws IOException {
        int opcion;

        do {
            String menu =
                    "=== GESTION DE TURNOS ===\n\n" +
                    "1. Agregar Paciente a la Cola\n" +
                    "2. Atender siguiente Paciente\n" +
                    "3. Ver la Cola de Prioridad\n" +
                    "4. Ver Turnos Atendidos\n" +
                    "5. Ayuda\n" +
                    "6. Volver al Menu Principal\n\n" +
                    "Seleccione una opcion:";

            String input = JOptionPane.showInputDialog(null, menu);
            
            if (input == null) return;
            else if (input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un numero.");
                continue;
            } else if (!input.matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "Solo se permiten numeros.");
                continue;
            } else {
                opcion = Integer.parseInt(input);
            }

            switch (opcion) {
                case 1 -> agregarAPrioridad();
                case 2 -> atenderPaciente();
                case 3 -> verCola(); 
                case 4 -> verTurnosAtendidos();
                case 5 -> mostrarAyudaTurnos();
                case 6 -> {
                    return;
                }
                default -> JOptionPane.showMessageDialog(null, "Opcion invalida");
            }
        } while (true);
    }
    
    // SUBMENU GRAFO
    private void menuGrafo() {
        int opcion;

        do {
            String menu =
                    "=== SISTEMA DE RUTAS DEL HOSPITAL ===\n\n" +
                    "1. Agregar nueva Area\n" +
                    "2. Conectar Areas\n" +
                    "3. Buscar Ruta entre Areas\n" +
                    "4. Ayuda del Sistema de Rutas\n" +
                    "5. Volver al Menu Principal\n\n" +
                    "Seleccione una opcion:";

            String input = JOptionPane.showInputDialog(null, menu);
            
            if (input == null) return;
            
            if (input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un numero.");
                continue;
            }
            
            if (!input.matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "Solo se permiten numeros.");
                continue;
            }
            
            opcion = Integer.parseInt(input);

            switch (opcion) {
                case 1 -> agregarAreaUI();
                case 2 -> conectarAreasUI();
                case 3 -> buscarRuta();
                case 4 -> mostrarAyudaRutas();
                case 5 -> { return; }
                default -> JOptionPane.showMessageDialog(null, "Opcion invalida");
            }
        } while (true);
    }
    
    // UI para agregar areas
    private void agregarAreaUI() {
        String area = JOptionPane.showInputDialog("Ingrese el nombre del area nueva:");
        if (area == null) return;

        area = area.trim().replaceAll("\\s+", " ");

        // Validacion estricta: solo letras y espacios
        if (!area.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ ]+$")) {
            JOptionPane.showMessageDialog(null, "Nombre de area invalido. Solo letras y espacios.");
            return;
        }
        
        grafo.agregarArea(area);
        JOptionPane.showMessageDialog(null, "Area registrada correctamente.");
    }

    // UI para conectar areas
    private void conectarAreasUI() {
        String a = JOptionPane.showInputDialog(grafo.listarAreas() + "\n\nIngrese el area de origen:");
        if (a == null) return;

        String b = JOptionPane.showInputDialog(grafo.listarAreas() + "\n\nIngrese el area de destino:");
        if (b == null) return;

        grafo.conectarAreas(a, b);
        JOptionPane.showMessageDialog(null, "Areas conectadas exitosamente.");
    }
    
    // Funciones de Pacientes
    private void insertarPaciente() {
        
        // NOMBRE
        String nombre = JOptionPane.showInputDialog("Ingrese nombre del paciente:");
        if (nombre == null)
            return;
        while (!Validador.validarNombre(nombre)) {
            nombre = JOptionPane.showInputDialog("Nombre invalido. Debe tener solo letras y al menos 3 caracteres:");
            if (nombre == null) 
                return;
        }
        
        // CEDULA
        String cedula = JOptionPane.showInputDialog("Ingrese cedula del paciente(9 digitos nacional / 15 DIMEX):");
        if (cedula == null) 
            return;
        while (!Validador.validarCedula(cedula)) {
            cedula = JOptionPane.showInputDialog("Cedula invalida. Debe ser 9 o 15 digitos:");
            if (cedula == null) 
                return;
        }

        // EDAD
        String edadStr = JOptionPane.showInputDialog("Ingrese edad del paciente:");
        if (edadStr == null) 
            return;
        while (!Validador.validarEdad(edadStr)) {
            edadStr = JOptionPane.showInputDialog("Edad invalida. Ingrese numero entre 0 y 99:");
            if (edadStr == null) 
                return;
        }
        int edad = Integer.parseInt(edadStr);

        // DIAGNOSTICO
        String diagnostico = JOptionPane.showInputDialog("Ingrese diagnostico (solo letras, minimo 3):");
        if (diagnostico == null) 
            return;
        while (!Validador.validarDiagnostico(diagnostico)) {
            diagnostico = JOptionPane.showInputDialog("Diagnostico Ingrese diagnostico (solo letras, minimo 3):");
            if (diagnostico == null) 
                return;
        }

        // PRIORIDAD
        String[] opciones = {"ALTA", "MEDIA", "BAJA"};
        String prioridadStr = (String) JOptionPane.showInputDialog(
                null, 
                "Seleccione prioridad:", 
                "Prioridad", 
                JOptionPane.QUESTION_MESSAGE, 
                null, 
                opciones, 
                opciones[0]
        );
        if (prioridadStr == null) return;
        Prioridad prioridad = Prioridad.valueOf(prioridadStr);

        // Normalizar nombre
        nombre = nombre.trim().replaceAll("\\s+", " ");
        nombre = nombre.substring(0,1).toUpperCase() + nombre.substring(1).toLowerCase();

        // Normalizar diagnostico
        diagnostico = diagnostico.trim().replaceAll("\\s+", " ");
        diagnostico = diagnostico.substring(0,1).toUpperCase() + diagnostico.substring(1).toLowerCase();
        
        // Crear Paciente y agregar al Arbol
        Paciente p = new Paciente(nombre, cedula, edad, diagnostico, prioridad);
        
        boolean insertado = arbol.insertarPaciente(p);  // Debe devolver true/false

        if (!insertado) {
            JOptionPane.showMessageDialog(null, "Ya existe un paciente con esa cedula");
        } else {
            JOptionPane.showMessageDialog(null, "Paciente insertado exitosamente");
        }
    }

    // Buscar paciente por cedula
    private void buscarPorCedula() {
        String cedula = JOptionPane.showInputDialog("Ingrese cedula a buscar:");
        if (cedula == null || cedula.trim().isBlank()) 
            return;

        Paciente p = arbol.buscarPacientePorCedula(cedula);

        if (p == null)
            JOptionPane.showMessageDialog(null, "Paciente no encontrado");
        else 
            JOptionPane.showMessageDialog(null, p.toTabbedWithHeader());
    }

    // Buscar paciente por nombre
    private void buscarPorNombre() {
        String nombre = JOptionPane.showInputDialog("Ingrese nombre a buscar:");
        if (nombre == null || nombre.trim().isBlank()) 
            return;

        Paciente p = arbol.buscarPacientePorNombre(nombre);

        if (p == null)
            JOptionPane.showMessageDialog(null, "Paciente no encontrado");
        else
            JOptionPane.showMessageDialog(null, p.toTabbedWithHeader());
    }
    
    // Eliminar paciente por cedula (interfaz)
    private void eliminarPacienteUI() {
        String cedula = JOptionPane.showInputDialog("Ingrese la cedula del paciente a eliminar: ");
        if (cedula == null) return;

        // Validar formato de cedula
        while (!Validador.validarCedula(cedula)) {
            cedula = JOptionPane.showInputDialog("Cedula invalida. Ingrese una cedula valida:");
            if (cedula == null) return;
        }
        
        Paciente p = arbol.buscarPacientePorCedula(cedula);
        if (p == null) {
            JOptionPane.showMessageDialog(null, "No existe un paciente con esa cedula.");
            return;
        }

        // Confirmacion
        int opcion = JOptionPane.showConfirmDialog(
            null,
            "Eliminar al paciente con cedula " + cedula + "?\n\n" + p.toTabbedWithHeader(),
            "Confirmar Eliminacion",
            JOptionPane.YES_NO_OPTION
        );

        if (opcion != JOptionPane.YES_OPTION) {
            return; // cancelar
        }

        boolean eliminado = arbol.eliminarPacientePorCedula(cedula);

        if (eliminado) {
            cola.eliminarPorCedula(cedula); // tambien eliminar de la cola
            JOptionPane.showMessageDialog(null, "Paciente eliminado correctamente.");
        } else {
        JOptionPane.showMessageDialog(null, "No se pudo eliminar el paciente.");
        }
    }
    
    // Listar todos los pacientes
    private void listarPacientes() {

        // Si no hay pacientes en el arbol
        if (arbol.estaVacio()) {
            JOptionPane.showMessageDialog(null, "No hay pacientes registrados");
            return;
        }
        
        // Obtener string de pacientes ordenados
        String lista = Paciente.getTableHeader() + arbol.listarPacientesEnOrden();
        JOptionPane.showMessageDialog(null, lista);
    }
    
    // FUNCIONES DE TURNOS
    private void agregarAPrioridad() {
        String cedula = JOptionPane.showInputDialog("Ingrese cedula del paciente:");
        if (cedula == null) return;

        Paciente p = arbol.buscarPacientePorCedula(cedula);
        if (p == null) {
            JOptionPane.showMessageDialog(null, "No existe un paciente con esa cedula.");
            return;
        }
        
        boolean agregado = cola.agregarTurno(p);

        if (!agregado) {
            JOptionPane.showMessageDialog(null, "El paciente ya esta en la cola.");
        } else {
            JOptionPane.showMessageDialog(null, "Paciente agregado a la cola de prioridad.");
        }
    }

    private void atenderPaciente() throws IOException {
        Paciente atendido = cola.atenderPaciente();
        if (atendido == null) {
            JOptionPane.showMessageDialog(null, "No hay pacientes en la cola.");
            return;
        }

        gestorTurnos.registrarTurno(atendido);
        JOptionPane.showMessageDialog(null, "Paciente atendido:\n" + atendido.toString());
    }
    
    private void verCola() {
        String lista = cola.mostrarCola();
        JOptionPane.showMessageDialog(null, lista.isBlank() ? "La cola esta vacia." : lista);
    }
    
    private void verTurnosAtendidos() throws IOException {
        String historial = gestorTurnos.leerTurnosAtendidos();

        if (historial == null || historial.isBlank()) {
            JOptionPane.showMessageDialog(null, "No hay turnos atendidos registrados.");
            return;
        }

        JOptionPane.showMessageDialog(null, historial);
    }
    

    // FUNCIONES DEL GRAFO
    private void buscarRuta() {
        
        // Mostrar Areas Actuales
        String lista = grafo.listarAreas() + "\n\nDesea agregar nuevas Areas?";
        int opcionAdd = JOptionPane.showConfirmDialog(
                null,
                lista,
                "Agregar Areas",
                JOptionPane.YES_NO_OPTION
        );
        
        // Permitir agregar nuevas Areas
        while (opcionAdd == JOptionPane.YES_OPTION) {
            String nueva = JOptionPane.showInputDialog("Ingrese el nombre del Area nueva:");
            if (nueva == null || nueva.trim().isEmpty()) break;
            
            grafo.agregarArea(nueva);
            JOptionPane.showMessageDialog(null, "Area agregada correctamente.");

            // preguntar si desea agregar otra
            opcionAdd = JOptionPane.showConfirmDialog(
                    null,
                    grafo.listarAreas() + "\n\nDesea agregar otra Area?",
                    "Agregar mas Areas",
                    JOptionPane.YES_NO_OPTION
            );
        }
    
        // Elegir origen
        String origen = JOptionPane.showInputDialog(
                grafo.listarAreas() + "\n\nIngrese el Area de Origen:"
        );
        if (origen == null) return;
        
        //Elegir destino
        String destino = JOptionPane.showInputDialog(
                grafo.listarAreas() + "\n\nIngrese el Area de Destino:"
        );
        if (destino == null) return;

        // Calcular ruta BFS
        JOptionPane.showMessageDialog(null, grafo.buscarRutaBFS(origen, destino));
    }
    
    // AYUDA
    private void mostrarAyudaGeneral() {
        JOptionPane.showMessageDialog(null,
                "Este sistema gestiona pacientes, turnos y rutas internas del hospital.\n\n" +
                "Use los submenus para acceder a cada modulo.\n" +
                "Los datos se guardan automaticamente al salir.");
    }

    private void mostrarAyudaPacientes() {
        JOptionPane.showMessageDialog(null,
                "AYUDA DE PACIENTES:\n\n" +
                "• Registrar: ingrese todos los datos con validacion.\n" +
                "• Buscar: por nombre o cedula.\n" +
                "• Listar: muestra todos los pacientes ordenados por cedula.");
    }

    private void mostrarAyudaTurnos() {
        JOptionPane.showMessageDialog(null,
                "AYUDA DE TURNOS:\n\n" +
                "• La cola usa prioridad ALTA > MEDIA > BAJA.\n" +
                "• Atender saca al paciente con mayor prioridad.\n" +
                "• Los turnos atendidos se guardan en archivo.");
    }

    private void mostrarAyudaRutas() {
        JOptionPane.showMessageDialog(null,
                "AYUDA SISTEMA DE RUTAS:\n\n" +
                "• Las areas estan conectadas como un grafo.\n" +
                "• Use BFS para encontrar la ruta más corta.\n" +
                "• Ingrese area origen y destino exactamente como aparece.");
    }

    // SALIDA
    private void salir() throws IOException {
        GestorArchivoPacientes.guardarEnArchivo(arbol);
        JOptionPane.showMessageDialog(null, "Gracias por utilizar el sistema");
    }
}    
