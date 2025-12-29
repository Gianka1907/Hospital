package logica;

public class Validador {
    
    // Validar nombre: solo letras y minimo 3 caracteres
    public static boolean validarNombre(String nombre) {
        if (nombre == null) 
            return false;
        nombre = nombre.trim();
        return nombre.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ]{3,}$");
    }

    // Validar cddula: 9 dígitos (nacional) o 15 digitos (DIMEX)
    public static boolean validarCedula(String cedula) {
        if (cedula == null) return false;
        cedula = cedula.trim();
        return cedula.matches("^\\d{9}$") || cedula.matches("^\\d{15}$");
    }

    // Validar edad: entre 0 y 99
    public static boolean validarEdad(String edad) {
        if (edad == null) 
            return false;

        edad = edad.trim();
        if (!edad.matches("^\\d{1,2}$"))
            return false;

        int e = Integer.parseInt(edad);
        return e >= 0 && e <= 99;
    }

    // Validar diagnostico: solo letras, minimo 3 caracteres
    public static boolean validarDiagnostico(String diag) {
        if (diag == null) 
            return false;
        
        diag = diag.trim();  // elimina espacios al inicio y final
        
        if (diag.length() < 3) 
            return false;  // minimo 3 caracteres
        
        // acepta letras y espacios internos
        return diag.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ ]+$"); 
    }
}
