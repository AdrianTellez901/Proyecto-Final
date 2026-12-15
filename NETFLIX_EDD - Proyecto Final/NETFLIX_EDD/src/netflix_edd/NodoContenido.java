package netflix_edd;


public class NodoContenido {

    private int idContenido;
    private String titulo;
    private String tipo; // "Pelicula" o "Serie"
    private NodoContenido siguiente;

    public NodoContenido(int idContenido, String titulo, String tipo) {
        this.idContenido = idContenido;
        this.titulo = titulo;
        this.tipo = tipo;
        this.siguiente = null;
    }

    public int getIdContenido() {
        return idContenido;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getTipo() {
        return tipo;
    }

    public NodoContenido getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoContenido siguiente) {
        this.siguiente = siguiente;
    }
}
