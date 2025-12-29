package modelo;

public class Paciente {
    private String nombre;
    private String cedula;
    private int edad;
    private String diagnostico;
    private Prioridad prioridad;
    
//constructores
    public Paciente(String nombre, String cedula, int edad, String diagnostico, Prioridad prioridad) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.edad = edad;
        this.diagnostico = diagnostico;
        this.prioridad = prioridad;
    }
//geteers
    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public int getEdad() {
        return edad;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

//setters    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }
    
    //metodo toString para la información del paciente
     public String toString() {
        return "Nombre: " + nombre + 
               "\nCédula: " + cedula + 
               "\nEdad: " + edad + 
               "\nDiagnóstico: " + diagnostico + 
               "\nPrioridad: " + prioridad;
    }
    // Método para el formato de archivo (CSV)
    public String toFileFormat() {
        return nombre + "\t" + cedula + "\t" + edad + "\t" + diagnostico + "\t" + prioridad;
    }
    
    // Formato para TABLA VISUAL
    public String toTableRow() {
        return String.format(
            "%-18s %-8s %-5d %-22s %-10s",
            nombre,
            cedula,
            edad,
            diagnostico,
            prioridad
        );
    }

    public static String getTableHeader() {
        return String.format(
            "%-18s %-8s %-5s %-28s %-10s",
            "NOMBRE",
            "CEDULA",
            "EDAD",
            "DIAGNOSTICO",
            "PRIORIDAD"
        ) + 
        "\n---------------------------------------------------------------------\n";
    }

    public String toTabbedWithHeader() {
        return getTableHeader() + toTableRow();
    }
}
