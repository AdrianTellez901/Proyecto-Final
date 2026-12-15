package netflix_edd;


public class NodoEpisodio {

    private int temporada;
    private Episodio episodio;
    private NodoEpisodio siguiente;
    private NodoEpisodio anterior;

    public NodoEpisodio(int temporada, Episodio episodio) {
        this.temporada = temporada;
        this.episodio = episodio;
        this.siguiente = null;
        this.anterior = null;
    }

    public int getTemporada() {
        return temporada;
    }

    public Episodio getEpisodio() {
        return episodio;
    }

    public NodoEpisodio getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoEpisodio siguiente) {
        this.siguiente = siguiente;
    }

    public NodoEpisodio getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoEpisodio anterior) {
        this.anterior = anterior;
    }
}
