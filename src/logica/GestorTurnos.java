package logica;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import modelo.Paciente;
import modelo.TurnoAtendido;

public class GestorTurnos {

    private ColaPrioridad cola;
    private static final String RUTA = "datos/turnosAtendidos.txt";

    public GestorTurnos(ColaPrioridad cola) {
        this.cola = cola;
    }

    public void registrarTurno(Paciente p) throws IOException {
        
        // Revisar si el archivo esta vacio
        File archivo = new File(RUTA);
        
        // Si no existe, crear archivo y carpeta
        if (!archivo.exists()) {
            archivo.getParentFile().mkdirs();
            archivo.createNewFile();
        }
        
        // Preparar objeto TurnoAtendido
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String fecha = LocalDateTime.now().format(formato);
    
        TurnoAtendido turno = new TurnoAtendido(
                fecha,
                p.getNombre(),
                p.getCedula(),
                p.getDiagnostico(),
                p.getPrioridad().toString()
        );
        
        // Escritura en archivo 
        FileWriter fw = new FileWriter(archivo, true);
        
        fw.write(turno.toFileFormat() + "\n");
        fw.close();
    }
    
    public String leerTurnosAtendidos() throws IOException {
        File archivo = new File("datos/turnosAtendidos.txt");

        if (!archivo.exists() || archivo.length() == 0) {
            return "";
        }
        
        FileReader fr = new FileReader(archivo);
        BufferedReader br = new BufferedReader(fr);
        
        StringBuilder sb = new StringBuilder();
        sb.append(TurnoAtendido.getTableHeader());

        String linea;
        
        while ((linea = br.readLine()) != null) {

            // columnas separadas por TAB
            String[] partes = linea.split("\t");
            
            if (partes.length == 5) {
                TurnoAtendido t = new TurnoAtendido(
                    partes[0], // fecha
                    partes[1], // nombre
                    partes[2], // cedula
                    partes[3], // diagnostico
                    partes[4]  // prioridad
                );
            
                sb.append(t.toTableRow()).append("\n");
            }
        }

        br.close();
        return sb.toString();
    }
}