package netflix_edd;


public class NodoHistorial {

    private String perfil;
    private String titulo;
    private String detalle; // ej: "Pelicula (169 min)" o "Serie - T1:Ep1 (48 min)"
    private NodoHistorial siguiente;

    public NodoHistorial(String perfil, String titulo, String detalle) {
        this.perfil = perfil;
        this.titulo = titulo;
        this.detalle = detalle;
        this.siguiente = null;
    }

    public String getPerfil() {
        return perfil;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDetalle() {
        return detalle;
    }

    public NodoHistorial getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoHistorial siguiente) {
        this.siguiente = siguiente;
    }
}
