package netflix_edd;


public class ColaVerDespues {

    private NodoContenido frente;
    private NodoContenido fin;
    private int tama;

    public ColaVerDespues() {
        frente = null;
        fin = null;
        tama = 0;
    }

    
    public boolean agregar(int idContenido, String titulo, String tipo) {
        if (existe(titulo, tipo)) {
            return false; 
        }
        NodoContenido nuevo = new NodoContenido(idContenido, titulo, tipo);
        if (frente == null) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
        tama++;
        return true;
    }

   
    public NodoContenido sacarSiguiente() {
        if (frente == null) {
            return null;
        }
        NodoContenido atendido = frente;
        frente = frente.getSiguiente();
        if (frente == null) {
            fin = null;
        }
        atendido.setSiguiente(null);
        tama--;
        return atendido;
    }

  
    public NodoContenido verPrimero() {
        return frente;
    }

    public boolean existe(String titulo, String tipo) {
        NodoContenido temp = frente;
        while (temp != null) {
            if (temp.getTitulo().equalsIgnoreCase(titulo) && temp.getTipo().equalsIgnoreCase(tipo)) {
                return true;
            }
            temp = temp.getSiguiente();
        }
        return false;
    }

    public void imprimir() {
        if (frente == null) {
            System.out.println("Tu lista 'Ver despues' esta vacia.");
            return;
        }
        System.out.println("=== MI LISTA / VER DESPUES (Cola FIFO - " + tama + " elementos) ===");
        NodoContenido temp = frente;
        int pos = 1;
        while (temp != null) {
            String etiqueta = (pos == 1) ? " <-- SIGUIENTE EN COLA" : "";
            System.out.println(" " + pos + ". [" + temp.getTipo() + "] " + temp.getTitulo() + etiqueta);
            temp = temp.getSiguiente();
            pos++;
        }
    }

   
    public int contarNodos() {
        return contarRec(frente);
    }

    private int contarRec(NodoContenido nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarRec(nodo.getSiguiente());
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int longitud() {
        return tama;
    }
}
