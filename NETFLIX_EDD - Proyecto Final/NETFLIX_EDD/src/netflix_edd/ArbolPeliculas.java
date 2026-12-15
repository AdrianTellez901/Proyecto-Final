package netflix_edd;


public class ArbolPeliculas {

    
    private class NodoArbol {
        Pelicula pelicula;
        NodoArbol izquierda;
        NodoArbol derecha;

        NodoArbol(Pelicula pelicula) {
            this.pelicula = pelicula;
            this.izquierda = null;
            this.derecha = null;
        }
    }

    private NodoArbol raiz;

    public ArbolPeliculas() {
        raiz = null;
    }

    
    public void insertar(Pelicula p) {
        raiz = insertarRec(raiz, p);
    }

    private NodoArbol insertarRec(NodoArbol actual, Pelicula p) {
        if (actual == null) {
            return new NodoArbol(p);
        }
        int cmp = p.getTitulo().compareToIgnoreCase(actual.pelicula.getTitulo());
        if (cmp < 0) {
            actual.izquierda = insertarRec(actual.izquierda, p);
        } else if (cmp > 0) {
            actual.derecha = insertarRec(actual.derecha, p);
        }
        return actual;
    }

    
    public Pelicula buscar(String titulo) {
        return buscarRec(raiz, titulo);
    }

    private Pelicula buscarRec(NodoArbol actual, String titulo) {
        if (actual == null) {
            return null;
        }
        int cmp = titulo.compareToIgnoreCase(actual.pelicula.getTitulo());
        if (cmp == 0) {
            return actual.pelicula;
        } else if (cmp < 0) {
            return buscarRec(actual.izquierda, titulo);
        } else {
            return buscarRec(actual.derecha, titulo);
        }
    }

   
    public void imprimirInOrden() {
        if (raiz == null) {
            System.out.println("El arbol de peliculas esta vacio.");
            return;
        }
        System.out.println("=== CATALOGO ORDENADO ALFABETICAMENTE (Recorrido InOrden del ABB) ===");
        inOrdenRec(raiz);
    }

    private void inOrdenRec(NodoArbol nodo) {
        if (nodo != null) {
            inOrdenRec(nodo.izquierda);
            nodo.pelicula.mostrar();
            inOrdenRec(nodo.derecha);
        }
    }

   
    public int contarNodos() {
        return contarNodosRec(raiz);
    }

    private int contarNodosRec(NodoArbol nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarNodosRec(nodo.izquierda) + contarNodosRec(nodo.derecha);
    }

   
    public void reconstruirDesdeCatalogo(Catalogo catalogo) {
        raiz = null;
        for (int i = 0; i < catalogo.getCantPeliculas(); i++) {
            insertar(catalogo.getPelicula(i));
        }
    }
}
