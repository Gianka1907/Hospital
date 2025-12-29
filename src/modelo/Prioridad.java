package modelo;

public enum Prioridad {
    ALTA("Alta"),
    MEDIA("Media"),
    BAJA("Baja");

    private final String texto;

    private Prioridad(String texto) {
        this.texto = texto;
    }

    @Override
    public String toString() {
        return texto;
    }
}
