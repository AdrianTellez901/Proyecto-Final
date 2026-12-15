package netflix_edd;


public class NodoPerfil {

    private String nombre;
    private boolean infantil;
    private NodoPerfil siguiente;

    public NodoPerfil() {
        siguiente = null;
    }

    public NodoPerfil(String nombre, boolean infantil) {
        this.nombre = nombre;
        this.infantil = infantil;
        siguiente = null;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isInfantil() {
        return infantil;
    }

    public void setInfantil(boolean infantil) {
        this.infantil = infantil;
    }

    public NodoPerfil getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoPerfil siguiente) {
        this.siguiente = siguiente;
    }
}
