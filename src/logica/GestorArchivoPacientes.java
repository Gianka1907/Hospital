package logica;

import modelo.Paciente;
import modelo.ArbolPacientes;
import modelo.Prioridad;
import java.io.*;

public class GestorArchivoPacientes {

    private static final String RUTA_ARCHIVO = "datos/pacientes.txt";

    // Cargar pacientes desde el archivo al arbol
    public static void cargarDesdeArchivo(ArbolPacientes arbol) throws IOException {
        File archivo = new File(RUTA_ARCHIVO);

        // Si el archivo no existe, crearlo y salir
        if (!archivo.exists()) {
            archivo.getParentFile().mkdirs();
            archivo.createNewFile();
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        String linea;

        while ((linea = br.readLine()) != null) {
            linea = linea.trim();
            
            // Saltar encabezado y lineas vacias
            if (linea.isEmpty() || linea.startsWith("NOMBRE") || linea.startsWith("---")) {
                continue;
            }

            // Usar TAB como separador
            String[] datos = linea.split("\t");
            
            if (datos.length == 5) {
                String nombre = datos[0].trim();
                String cedula = datos[1].trim();
                int edad = Integer.parseInt(datos[2].trim());
                String diagnostico = datos[3].trim();
                Prioridad prioridad = Prioridad.valueOf(datos[4].trim().toUpperCase());

                Paciente paciente = new Paciente(nombre, cedula, edad, diagnostico, prioridad);
                arbol.insertarPaciente(paciente);
            }
        }

        br.close();
    }

    // Guardar pacientes del arbol al archivo con encabezado y tabulado
    public static void guardarEnArchivo(ArbolPacientes arbol) throws IOException {
        
        BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_ARCHIVO));

        // Encabezado siempre visible
        bw.write(
            "NOMBRE\tCEDULA\tEDAD\tDIAGNOSTICO\tPRIORIDAD\n" +
            "-------------------------------------------------------------\n"
        );
        
        if (!arbol.estaVacio()) {
            StringBuilder sb = new StringBuilder();
            arbol.listarPreorden(arbol.getRaiz(), sb); // Preorden para guardar
            bw.write(sb.toString());
        }
        bw.close();
    }
}
