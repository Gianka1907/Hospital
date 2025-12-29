package logica;

public class GrafoHospital {

    private String[] areas;
    private int N;
    private int[][] matriz;

public GrafoHospital() {
    
    //AREAS INICIALES
    areas = new String[] {
        "Recepcion",
        "Emergencias",
        "Radiologia",
        "Cirugia",
        "Laboratorio",
        "Farmacia",
        "UCI"
    };
    
    // TAMANO y MATRIZ
    N = areas.length;
    matriz = new int[N][N];

    // CONEXIONES PREDEFINIDAS 
    conectarAreas("Recepcion", "Emergencias");
    conectarAreas("Emergencias", "Radiologia");
    conectarAreas("Emergencias", "Cirugia");
    conectarAreas("Cirugia", "UCI");
    
    conectarAreas("Recepcion", "Laboratorio");
    conectarAreas("Laboratorio", "Farmacia");
    conectarAreas("Laboratorio", "UCI");
    }
    
    public String listarAreas() {
        StringBuilder sb = new StringBuilder("AREAS DISPONIBLES:\n\n");
        for (int i = 0; i < N; i++) {
            sb.append("• ").append(areas[i]).append("\n");
        }
        return sb.toString();
    }
    
    // Normalizar texto
    private String normalizar(String s) {
        return s.toLowerCase().trim();
    }

    // Buscar índice de un area
    private int obtenerIndice(String area) {
        if (area == null) return -1;
        
        area = normalizar(area);
        
        for (int i = 0; i < N; i++) {
            if (normalizar(areas[i]).equals(area)) {
                return i;
            }
        }
        return -1;
    }
    
    
    // Agregar un area nueva dinamicamente
    public void agregarArea(String nueva) {
        if (nueva == null || nueva.trim().isEmpty()) return;

        nueva = nueva.trim().replaceAll("\\s+", " ");

        // Validar solo letras y espacios
        if (!nueva.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ ]+$")) return;

        String normalizada = normalizar(nueva);
    
        // Verificar si ya existe
        for (int i = 0; i < N; i++) {
            if (normalizar(areas[i]).equals(normalizada)) return; // ya existe
        }

        // Crear nuevo arreglo de areas
        String[] nuevasAreas = new String[N + 1];

        for (int i = 0; i < N; i++) {
            nuevasAreas[i] = areas[i];
        }
        nuevasAreas[N] = nueva; // conservar formato original

        // Crear nueva matriz NxN
        int[][] nuevaMatriz = new int[N + 1][N + 1];

        // Copiar matriz vieja a la nueva
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                nuevaMatriz[i][j] = matriz[i][j];
            }
        }

        // Reemplazar estructuras
        areas = nuevasAreas;
        matriz = nuevaMatriz;

        N++; // aumentar cantidad real de áreas
    }

    // Conectar dos areas
    public void conectarAreas(String a, String b) {
        int i = obtenerIndice(a);
        int j = obtenerIndice(b);

        if (i == -1 || j == -1) return;

        matriz[i][j] = 1;
        matriz[j][i] = 1;
    }

    // BFS manual usando SOLO arreglos
    public String buscarRutaBFS(String inicio, String fin) {

        int ini = obtenerIndice(inicio);
        int dest = obtenerIndice(fin);

        if (ini == -1 || dest == -1) {
            return "Una de las areas no existe.";
        }

        boolean[] visitado = new boolean[N];
        int[] padre = new int[N];

        for (int i = 0; i < N; i++) {
            padre[i] = -1;
        }

        // Cola con arreglo
        int[] cola = new int[N];
        int front = 0, rear = 0;

        visitado[ini] = true;
        cola[rear++] = ini;

        boolean encontrado = false;

        while (front != rear) {
            int actual = cola[front++];
            
            if (actual == dest) {
                encontrado = true;
                break;
            }

            for (int i = 0; i < N; i++) {
                if (matriz[actual][i] == 1 && !visitado[i]) {
                    visitado[i] = true;
                    padre[i] = actual;
                    cola[rear++] = i;
                }
            }
        }

        if (!encontrado) {
            return "No existe ruta entre esas areas.";
        }

        // Reconstruir ruta
        String ruta = "";
        int nodo = dest;

        while (nodo != -1) {
            ruta = areas[nodo] + (ruta.isEmpty() ? "" : " → ") + ruta;
            nodo = padre[nodo];
        }

        return "Ruta encontrada:\n" + ruta;
    }
}