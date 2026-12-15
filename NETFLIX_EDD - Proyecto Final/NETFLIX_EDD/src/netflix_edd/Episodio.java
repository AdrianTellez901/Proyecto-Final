package netflix_edd;


public class Episodio {

    private int numero;
    private String titulo;
    private int duracion; // en minutos

    public Episodio() {
    }

    public Episodio(int numero, String titulo, int duracion) {
        this.numero = numero;
        this.titulo = titulo;
        this.duracion = duracion;
    }

    public void mostrar() {
        System.out.println("   Ep. " + numero + ": " + titulo + " (" + duracion + " min)");
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
}
