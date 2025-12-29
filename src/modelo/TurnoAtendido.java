package modelo;

public class TurnoAtendido {
    private String fechaHora;
    private String nombre;
    private String cedula;
    private String diagnostico;
    private String prioridad;

    public TurnoAtendido(String fechaHora, String nombre, String cedula, String diagnostico, String prioridad) {
        this.fechaHora = fechaHora;
        this.nombre = nombre;
        this.cedula = cedula;
        this.diagnostico = diagnostico;
        this.prioridad = prioridad;
    }

    public String toFileFormat() {
        return fechaHora + "\t" + nombre + "\t" + cedula + "\t" + diagnostico + "\t" + prioridad;
    }

    public String toTableRow() {
        return String.format(
            "%-20s %-18s %-12s %-20s %-10s",
            fechaHora,
            nombre,
            cedula,
            diagnostico,
            prioridad
        );
    }

    public static String getTableHeader() {
        return String.format(
            "%-20s %-18s %-12s %-20s %-10s\n",
            "FECHA HORA",
            "NOMBRE",
            "CEDULA",
            "DIAGNOSTICO",
            "PRIORIDAD"
        ) + 
        "-------------------------------------------------------------------------------\n";
    }
}
