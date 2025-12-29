package modelo;

public class NodoPaciente {
    private Paciente paciente;
    private NodoPaciente izquierdo;
    private NodoPaciente derecho;
    private int altura;
    
    // Constructor
    public NodoPaciente(Paciente paciente) {
        this.paciente = paciente;
        this.izquierdo = null;
        this.derecho = null;
        this.altura = 1; // Nodo nuevo tiene altura 1
    }
    
    // Getters
    public Paciente getPaciente() {
        return paciente;
    }
    
    public NodoPaciente getIzquierdo() {
        return izquierdo;
    }
    
    public NodoPaciente getDerecho() {
        return derecho;
    }
    
    public int getAltura() {
        return altura;
    }
    
    // Setters
    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }
    
    public void setIzquierdo(NodoPaciente izquierdo) {
        this.izquierdo = izquierdo;
    }
    
    public void setDerecho(NodoPaciente derecho) {
        this.derecho = derecho;
    }
    
    public void setAltura(int altura) {
        this.altura = altura;
    }
}
