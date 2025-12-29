package logica;

import modelo.Paciente;
import modelo.Prioridad;

public class ColaPrioridad {

    private Paciente[] cola;   // arreglo nativo
    private int size;          // cantidad actual de elementos
    private final int CAPACIDAD_MAX = 50; // límite sugerido

    // Constructor
    public ColaPrioridad() {
        cola = new Paciente[CAPACIDAD_MAX];
        size = 0;
    }

    // Insertar paciente manteniendo orden por prioridad
    public boolean agregarTurno(Paciente p) {
        //Verificar duplicado
        for (int k = 0; k < size; k++) {
            if (cola[k].getCedula().equals(p.getCedula())) {
               return false; // ya esta en la cola
            }
        }
        
        if (size >= CAPACIDAD_MAX) {
            return false; // no hay espacio
        }
        
        // insertar ordenado por prioridad
        int i = size - 1;

        // Mover elementos a la derecha mientras tengan menor prioridad
        while (i >= 0 && compararPrioridad(cola[i].getPrioridad(), p.getPrioridad()) < 0) {
            cola[i + 1] = cola[i];
            i--;
        }

        // Insertar paciente ordenado por prioridad
        cola[i + 1] = p;
        size++;

        return true;
    }

    // Extraer (atender) el paciente con mayor prioridad (posicion 0)
    public Paciente atenderPaciente() {
        if (size == 0) return null;

        Paciente atendido = cola[0];

        // Correr todos a la izquierda
        for (int i = 0; i < size - 1; i++) {
            cola[i] = cola[i + 1];
        }

        cola[size - 1] = null;
        size--;
        return atendido;
    }

    // Mostrar cola completa
    public String mostrarCola() {
        if (size == 0) {
            return "";  // MenuHospital mostrara "La cola esta vacia"
        }

        StringBuilder sb = new StringBuilder();
        
        // TITULO
        sb.append("COLA DE PRIORIDAD\n");
        sb.append("-------------------------------------------------------------\n");

        // ENCABEZADO TABULADO
        sb.append(Paciente.getTableHeader());

        // FILAS TABULADAS
        for (int i = 0; i < size; i++) {
            sb.append(cola[i].toTableRow()).append("\n");
        }

        return sb.toString();
    }

    // Método interno para comparar prioridad correctamente
    private int compararPrioridad(Prioridad p1, Prioridad p2) {
        // ALTA > MEDIA > BAJA
        return p1.ordinal() - p2.ordinal();
    }

    // Saber si esta vacía
    public boolean estaVacia() {
        return size == 0;
    }

    // Obtener tamano
    public int getSize() {
        return size;
    }
    
    public boolean eliminarPorCedula(String cedula) {
        // Buscar el índice correcto solo dentro del tamano real
        for (int i = 0; i < size; i++) {
            if (cola[i].getCedula().equals(cedula)) {

                // Correr elementos hacia la izquierda
                for (int j = i; j < size - 1; j++) {
                    cola[j] = cola[j + 1];
                }

                // Ultimo queda null
                cola[size - 1] = null;

                // Ajustar tamano real
                size--;

                return true;
            }
        }
        return false; // No estaba en la cola
    }
}
