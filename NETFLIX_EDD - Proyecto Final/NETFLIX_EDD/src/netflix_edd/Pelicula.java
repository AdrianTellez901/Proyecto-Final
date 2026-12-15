package netflix_edd;


public class Pelicula {

    private int id;
    private String titulo;
    private String genero;
    private int anio;
    private int duracion;      // en minutos
    private int calificacion;  // de 1 a 5 estrellas

    public Pelicula() {
    }

    public Pelicula(int id, String titulo, String genero, int anio, int duracion, int calificacion) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.anio = anio;
        this.duracion = duracion;
        this.calificacion = calificacion;
    }

    public void mostrar() {
        System.out.println("[" + id + "] " + titulo + " (" + anio + ") - " + genero
                + " - " + duracion + " min - " + estrellas());
    }

    
    public String estrellas() {
        String texto = "";
        for (int i = 0; i < calificacion; i++) {
            texto = texto + "*";
        }
        return texto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }
}
