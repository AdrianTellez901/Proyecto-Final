package netflix_edd;


public class Serie {

    private int id;
    private String titulo;
    private String genero;
    private Episodio[][] temporadas;

   
    public Serie(int id, String titulo, String genero, int[] episodiosPorTemporada) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;

        // Primero se crean los renglones (temporadas)...
        temporadas = new Episodio[episodiosPorTemporada.length][];
        // ...y despues cada renglon con su propio tamanio
        for (int i = 0; i < episodiosPorTemporada.length; i++) {
            temporadas[i] = new Episodio[episodiosPorTemporada[i]];
        }
    }

   
    public void agregarEpisodio(int temporada, int numero, String titulo, int duracion) {
        if (temporada < 1 || temporada > temporadas.length) {
            throw new RuntimeException("La temporada " + temporada + " no existe");
        }
        if (numero < 1 || numero > temporadas[temporada - 1].length) {
            throw new RuntimeException("El episodio " + numero + " no existe en la temporada " + temporada);
        }
        temporadas[temporada - 1][numero - 1] = new Episodio(numero, titulo, duracion);
    }

    public void mostrar() {
        System.out.println("[" + id + "] " + titulo + " - " + genero + " - "
                + temporadas.length + " temporada(s), " + totalEpisodios()
                + " episodios (" + duracionTotalRecursiva() + " min)");
    }

    public void mostrarEpisodios() {
        System.out.println("=== " + titulo + " ===");
        for (int i = 0; i < temporadas.length; i++) {
            System.out.println(" Temporada " + (i + 1) + ":");
            for (int j = 0; j < temporadas[i].length; j++) {
                if (temporadas[i][j] != null) {
                    temporadas[i][j].mostrar();
                } else {
                    System.out.println("   Ep. " + (j + 1) + ": (proximamente)");
                }
            }
        }
        System.out.println(" Duracion total (calculo recursivo): " + duracionTotalRecursiva() + " min");
    }

    public int totalEpisodios() {
        int total = 0;
        for (int i = 0; i < temporadas.length; i++) {
            total = total + temporadas[i].length;
        }
        return total;
    }

    // Suma la duracion de todos los episodios de forma iterativa
    public int duracionTotal() {
        int total = 0;
        for (int i = 0; i < temporadas.length; i++) {
            for (int j = 0; j < temporadas[i].length; j++) {
                if (temporadas[i][j] != null) {
                    total = total + temporadas[i][j].getDuracion();
                }
            }
        }
        return total;
    }

    public int duracionTotalRecursiva() {
        return sumarDuracionRec(0, 0);
    }

    private int sumarDuracionRec(int temp, int ep) {
        if (temp >= temporadas.length) {
            return 0; // caso base: ya no hay mas temporadas
        }
        if (ep >= temporadas[temp].length) {
            return sumarDuracionRec(temp + 1, 0); // pasa a la siguiente temporada
        }
        int duracionActual = (temporadas[temp][ep] != null) ? temporadas[temp][ep].getDuracion() : 0;
        return duracionActual + sumarDuracionRec(temp, ep + 1);
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public Episodio[][] getTemporadas() {
        return temporadas;
    }
}
