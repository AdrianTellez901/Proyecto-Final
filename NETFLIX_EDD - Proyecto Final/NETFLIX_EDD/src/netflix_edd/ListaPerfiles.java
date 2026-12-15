package netflix_edd;


public class ListaPerfiles {

    private NodoPerfil inicio;
    private NodoPerfil fin;
    private int tama;

    public static final int MAX_PERFILES = 5;

    public ListaPerfiles() {
        inicio = null;
        fin = null;
        tama = 0;
    }

    public boolean agregar(String nombre, boolean infantil) {
        if (tama >= MAX_PERFILES) {
            return false;
        }
        if (buscar(nombre) != null) {
            return false;
        }
        NodoPerfil nuevo = new NodoPerfil(nombre, infantil);
        if (inicio == null) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
        tama++;
        return true;
    }

    public NodoPerfil buscar(String nombre) {
        NodoPerfil temp = inicio;
        while (temp != null) {
            if (temp.getNombre().equalsIgnoreCase(nombre)) {
                return temp;
            }
            temp = temp.getSiguiente();
        }
        return null;
    }

    public int obtenerIndice(String nombre) {
        NodoPerfil temp = inicio;
        int idx = 0;
        while (temp != null) {
            if (temp.getNombre().equalsIgnoreCase(nombre)) {
                return idx;
            }
            temp = temp.getSiguiente();
            idx++;
        }
        return -1;
    }

    public NodoPerfil obtenerEn(int posicion) {
        if (posicion < 0 || posicion >= tama) {
            throw new RuntimeException("La posicion " + posicion + " no es valida");
        }
        NodoPerfil temp = inicio;
        for (int i = 0; i < posicion; i++) {
            temp = temp.getSiguiente();
        }
        return temp;
    }

    public boolean eliminar(String nombre) {
        if (inicio == null) {
            return false;
        }
        // Caso 1: es el primero
        if (inicio.getNombre().equalsIgnoreCase(nombre)) {
            inicio = inicio.getSiguiente();
            if (inicio == null) {
                fin = null;
            }
            tama--;
            return true;
        }
        NodoPerfil temp = inicio;
        while (temp.getSiguiente() != null) {
            if (temp.getSiguiente().getNombre().equalsIgnoreCase(nombre)) {
                NodoPerfil borrar = temp.getSiguiente();
                temp.setSiguiente(borrar.getSiguiente()); // nos "saltamos" el nodo
                if (borrar == fin) {
                    fin = temp;
                }
                tama--;
                return true; // el nodo borrado lo limpia el Garbage Collector
            }
            temp = temp.getSiguiente();
        }
        return false;
    }

    public void imprimir() {
        NodoPerfil temp = inicio;
        int num = 1;
        while (temp != null) {
            String tipo = "";
            if (temp.isInfantil()) {
                tipo = " (infantil)";
            }
            System.out.println(num + ". " + temp.getNombre() + tipo);
            temp = temp.getSiguiente();
            num++;
        }
    }

    public void imprimirEnlaces() {
        NodoPerfil temp = inicio;
        while (temp != null) {
            System.out.print("[" + temp.getNombre() + "] -> ");
            temp = temp.getSiguiente();
        }
        System.out.println("null");
    }

    public int contarNodosRecursivo() {
        return contarRec(inicio);
    }

    private int contarRec(NodoPerfil nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarRec(nodo.getSiguiente());
    }

    public int longitud() {
        return tama;
    }

    public boolean estaVacia() {
        return inicio == null;
    }
}
