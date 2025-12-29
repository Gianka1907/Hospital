package modelo;

public class ArbolPacientes {
    private NodoPaciente raiz;
    
    // Constructor
    public ArbolPacientes() {
        this.raiz = null;
    }
    
    // Insertar Paciente
    public boolean insertarPaciente(Paciente paciente) {
        int antes = contarNodos(raiz);
        raiz = insertarRecursivo(raiz, paciente);
        int despues = contarNodos(raiz);
        return despues > antes; // si no cambió, fue duplicado
    }
    
    // Eliminar Paciente por Cedula
    public boolean eliminarPacientePorCedula(String cedula) {
        int antes = contarNodos(raiz);
        raiz = eliminarRecursivo(raiz, cedula);
        int despues = contarNodos(raiz);
        // si hay menos nodos, se elimino uno
        return despues < antes;
    }
    
    private int contarNodos(NodoPaciente nodo) {
    if (nodo == null) return 0;
    return 1 + contarNodos(nodo.getIzquierdo()) + contarNodos(nodo.getDerecho());
    }
    
    // Metodo recursivo para insertar y balancear
    private NodoPaciente insertarRecursivo(NodoPaciente nodo, Paciente paciente) {
        // 1. Realizar inserción normal de BST
        if (nodo == null) {
            return new NodoPaciente(paciente);
        }
        
        // Comparar por cedula
        int comparacion = paciente.getCedula().compareTo(nodo.getPaciente().getCedula());
        
        if (comparacion < 0) {
            nodo.setIzquierdo(insertarRecursivo(nodo.getIzquierdo(), paciente));
        } else if (comparacion > 0) {
            nodo.setDerecho(insertarRecursivo(nodo.getDerecho(), paciente));
        } else {
            return nodo; // Cedula duplicada, no insertar
        }
        
        // Actualizar altura del nodo actual
        nodo.setAltura(1 + Math.max(obtenerAltura(nodo.getIzquierdo()), obtenerAltura(nodo.getDerecho())));
        
        // Obtener el factor de balance
        int balance = obtenerBalance(nodo);
        
        // Si el nodo esta desbalanceado, hay 4 casos:
        // Caso Izquierda-Izquierda
        if (balance > 1 && paciente.getCedula().compareTo(nodo.getIzquierdo().getPaciente().getCedula()) < 0) {
            return rotarDerecha(nodo);
        }
        
        // Caso Derecha-Derecha
        if (balance < -1 && paciente.getCedula().compareTo(nodo.getDerecho().getPaciente().getCedula()) > 0) {
            return rotarIzquierda(nodo);
        }
        
        // Caso Izquierda-Derecha
        if (balance > 1 && paciente.getCedula().compareTo(nodo.getIzquierdo().getPaciente().getCedula()) > 0) {
            nodo.setIzquierdo(rotarIzquierda(nodo.getIzquierdo()));
            return rotarDerecha(nodo);
        }
        
        // Caso Derecha-izquierda
        if (balance < -1 && paciente.getCedula().compareTo(nodo.getDerecho().getPaciente().getCedula()) < 0) {
            nodo.setDerecho(rotarDerecha(nodo.getDerecho()));
            return rotarIzquierda(nodo);
        }
        return nodo;
    }
    
    // Metodo recursivo para eliminar y rebalancear
    private NodoPaciente eliminarRecursivo(NodoPaciente nodo, String cedula) {
        if (nodo == null) {
            return null;
        }

        int comparacion = cedula.compareTo(nodo.getPaciente().getCedula());

        // Buscar el nodo a eliminar
        if (comparacion < 0) {
            nodo.setIzquierdo(eliminarRecursivo(nodo.getIzquierdo(), cedula));
        } else if (comparacion > 0) {
            nodo.setDerecho(eliminarRecursivo(nodo.getDerecho(), cedula));
        } else {
            // Encontramos el nodo a eliminar

            // Caso 1: un hijo o ninguno
            if (nodo.getIzquierdo() == null || nodo.getDerecho() == null) {
                NodoPaciente temp = (nodo.getIzquierdo() != null) 
                                    ? nodo.getIzquierdo() 
                                    : nodo.getDerecho();

                // Sin hijos
                if (temp == null) {
                    nodo = null;
                } else {
                    // Un solo hijo
                    nodo = temp;
                }
            } else {
                // Caso 2: dos hijos
                // Buscamos el sucesor en-orden (minimo en el subarbol derecho)
                NodoPaciente sucesor = nodo.getDerecho();
                while (sucesor.getIzquierdo() != null) {
                    sucesor = sucesor.getIzquierdo();
                }

                // Copiamos los datos del sucesor
                nodo.setPaciente(sucesor.getPaciente());

                // Eliminamos el sucesor duplicado
                nodo.setDerecho(eliminarRecursivo(
                        nodo.getDerecho(), 
                        sucesor.getPaciente().getCedula()
                ));
            }
        }

        // Si el arbol quedo vacio en esta rama
        if (nodo == null) {
            return null;
        }

        // Actualizar altura
        nodo.setAltura(1 + Math.max(
                obtenerAltura(nodo.getIzquierdo()),
                obtenerAltura(nodo.getDerecho())
        ));

        // Rebalancear
        int balance = obtenerBalance(nodo);

        // Caso Izquierda-Izquierda
        if (balance > 1 && obtenerBalance(nodo.getIzquierdo()) >= 0) {
            return rotarDerecha(nodo);
        }

        // Caso Izquierda-Derecha
        if (balance > 1 && obtenerBalance(nodo.getIzquierdo()) < 0) {
            nodo.setIzquierdo(rotarIzquierda(nodo.getIzquierdo()));
            return rotarDerecha(nodo);
        }

        // Caso Derecha-Derecha
        if (balance < -1 && obtenerBalance(nodo.getDerecho()) <= 0) {
            return rotarIzquierda(nodo);
        }

        // Caso Derecha-Izquierda
        if (balance < -1 && obtenerBalance(nodo.getDerecho()) > 0) {
            nodo.setDerecho(rotarDerecha(nodo.getDerecho()));
            return rotarIzquierda(nodo);
        }

        return nodo;
    }
    
    // Obtener altura de un nodo
    private int obtenerAltura(NodoPaciente nodo) {
        if (nodo == null) {
            return 0;
        }
        return nodo.getAltura();
    }
    
    // Obtener factor de balance de un nodo
    private int obtenerBalance(NodoPaciente nodo) {
        if (nodo == null) {
            return 0;
        }
        return obtenerAltura(nodo.getIzquierdo()) - obtenerAltura(nodo.getDerecho());
    }
    
    // Rotacion a la derecha
    private NodoPaciente rotarDerecha(NodoPaciente y) {
        NodoPaciente x = y.getIzquierdo();
        NodoPaciente T2 = x.getDerecho();
        
        // Realizar rotacion
        x.setDerecho(y);
        y.setIzquierdo(T2);
        
        // Actualizar alturas
        y.setAltura(Math.max(obtenerAltura(y.getIzquierdo()), 
                             obtenerAltura(y.getDerecho())) + 1);
        x.setAltura(Math.max(obtenerAltura(x.getIzquierdo()), 
                             obtenerAltura(x.getDerecho())) + 1);
        return x;
    }
    
    // Rotacion a la izquierda
    private NodoPaciente rotarIzquierda(NodoPaciente x) {
        NodoPaciente y = x.getDerecho();
        NodoPaciente T2 = y.getIzquierdo();
        
        // Realizar rotacion
        y.setIzquierdo(x);
        x.setDerecho(T2);
        
        // Actualizar alturas
        x.setAltura(Math.max(obtenerAltura(x.getIzquierdo()), 
                             obtenerAltura(x.getDerecho())) + 1);
        y.setAltura(Math.max(obtenerAltura(y.getIzquierdo()), 
                             obtenerAltura(y.getDerecho())) + 1);
        return y;
    }
    
    // Buscar paciente por cedula
    public Paciente buscarPacientePorCedula(String cedula) {
        return buscarPorCedulaRecursivo(raiz, cedula);
    }
    
    private Paciente buscarPorCedulaRecursivo(NodoPaciente nodo, String cedula) {
        if (nodo == null) {
            return null;
        }
        
        int comparacion = cedula.compareTo(nodo.getPaciente().getCedula());
        
        if (comparacion == 0) {
            return nodo.getPaciente();
        } else if (comparacion < 0) {
            return buscarPorCedulaRecursivo(nodo.getIzquierdo(), cedula);
        } else {
            return buscarPorCedulaRecursivo(nodo.getDerecho(), cedula);
        }
    }
    
    // Buscar paciente por nombre (busqueda completa)
    public Paciente buscarPacientePorNombre(String nombre) {
        return buscarPorNombreRecursivo(raiz, nombre);
    }
    
    private Paciente buscarPorNombreRecursivo(NodoPaciente nodo, String nombre) {
        if (nodo == null) {
            return null;
        }
        
        // Buscar en el nodo actual
        if (nodo.getPaciente().getNombre().equalsIgnoreCase(nombre)) {
            return nodo.getPaciente();
        }
        
        // Buscar en subarbol izquierdo
        Paciente encontrado = buscarPorNombreRecursivo(nodo.getIzquierdo(), nombre);
        if (encontrado != null) {
            return encontrado;
        }
        
        // Buscar en subarbol derecho
        return buscarPorNombreRecursivo(nodo.getDerecho(), nombre);
    }
    
    // Listar pacientes en orden
    public String listarPacientesEnOrden() {
        StringBuilder sb = new StringBuilder();
        listarEnOrdenRecursivo(raiz, sb);
        return sb.toString();
    }

    private void listarEnOrdenRecursivo(NodoPaciente nodo, StringBuilder sb) {
        if (nodo != null) {
            listarEnOrdenRecursivo(nodo.getIzquierdo(), sb);
            sb.append(nodo.getPaciente().toTableRow()).append("\n");
            listarEnOrdenRecursivo(nodo.getDerecho(), sb);
        }
    }
    
    // Listar pacientes en preorden (para guardar en archivo)
    public void listarPreorden(NodoPaciente nodo, StringBuilder sb) {
        if (nodo != null) {
            sb.append(nodo.getPaciente().toFileFormat()).append("\n");
            listarPreorden(nodo.getIzquierdo(), sb);
            listarPreorden(nodo.getDerecho(), sb);
        }
    }
    
    // Obtener raiz (para guardar en archivo)
    public NodoPaciente getRaiz() {
        return raiz;
    }
    
    // Verificar si el arbol esta vacio
    public boolean estaVacio() {
        return raiz == null;
    }
}
