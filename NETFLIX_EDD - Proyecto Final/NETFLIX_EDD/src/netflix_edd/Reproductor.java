package netflix_edd;


public class Reproductor {

    private String nombreSerie;
    private NodoEpisodio inicio;
    private NodoEpisodio fin;
    private NodoEpisodio actual;

    public Reproductor() {
        inicio = null;
        fin = null;
        actual = null;
    }

    public void cargarSerie(Serie serie) {
        nombreSerie = serie.getTitulo();
        inicio = null;
        fin = null;
        actual = null;

        Episodio[][] temps = serie.getTemporadas();
        for (int i = 0; i < temps.length; i++) {
            for (int j = 0; j < temps[i].length; j++) {
                if (temps[i][j] != null) {
                    agregarAlFinal(i + 1, temps[i][j]);
                }
            }
        }
        actual = inicio;
    }

    private void agregarAlFinal(int temporada, Episodio ep) {
        NodoEpisodio nuevo = new NodoEpisodio(temporada, ep);
        if (inicio == null) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            nuevo.setAnterior(fin);
            fin = nuevo;
        }
    }

    public boolean estaVacio() {
        return inicio == null;
    }

    public NodoEpisodio getActual() {
        return actual;
    }

    public boolean siguiente() {
        if (actual != null && actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
            return true;
        }
        return false;
    }

    public boolean anterior() {
        if (actual != null && actual.getAnterior() != null) {
            actual = actual.getAnterior();
            return true;
        }
        return false;
    }

    public void irAlInicio() {
        actual = inicio;
    }

    public void irAlFinal() {
        actual = fin;
    }

    public void mostrarActual() {
        if (actual == null) {
            System.out.println("No hay episodios disponibles en esta serie.");
            return;
        }
        Episodio ep = actual.getEpisodio();
        String ant = (actual.getAnterior() != null)
                ? "T" + actual.getAnterior().getTemporada() + ":Ep." + actual.getAnterior().getEpisodio().getNumero()
                : "ninguno";
        String sig = (actual.getSiguiente() != null)
                ? "T" + actual.getSiguiente().getTemporada() + ":Ep." + actual.getSiguiente().getEpisodio().getNumero()
                : "ninguno";

        System.out.println("------------------------------------------");
        System.out.println(" REPRODUCIENDO: " + nombreSerie);
        System.out.println(" Temporada " + actual.getTemporada() + " - Ep. " + ep.getNumero()
                + ": " + ep.getTitulo() + " (" + ep.getDuracion() + " min)");
        System.out.println(" [<- Anterior: " + ant + " | Siguiente ->: " + sig + "]");
        System.out.println("------------------------------------------");
    }

    public int contarNodos() {
        return contarNodosRec(inicio);
    }

    private int contarNodosRec(NodoEpisodio nodo) {
        if (nodo == null) {
            return 0; // caso base
        }
        return 1 + contarNodosRec(nodo.getSiguiente()); 
    }

    public void imprimirEnlaces() {
        NodoEpisodio temp = inicio;
        System.out.print("null <- ");
        while (temp != null) {
            String marca = (temp == actual) ? "*" : "";
            System.out.print("[" + marca + "T" + temp.getTemporada() + ":Ep"
                    + temp.getEpisodio().getNumero() + marca + "]");
            if (temp.getSiguiente() != null) {
                System.out.print(" <-> ");
            }
            temp = temp.getSiguiente();
        }
        System.out.println(" -> null");
    }
}
