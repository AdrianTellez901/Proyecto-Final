package netflix_edd;


public class Catalogo {

    private Pelicula[] peliculas;
    private int cantPeliculas;   

    private Serie[] series;
    private int cantSeries;

    public Catalogo() {
       
        peliculas = new Pelicula[3];
        cantPeliculas = 0;
        series = new Serie[2];
        cantSeries = 0;
    }

    // ===================== PELICULAS =====================

    public void agregarPelicula(Pelicula p) {
        if (cantPeliculas == peliculas.length) {
            crecerPeliculas();
        }
        peliculas[cantPeliculas] = p;
        cantPeliculas++;
    }

   
    private void crecerPeliculas() {
        Pelicula[] nuevo = new Pelicula[peliculas.length * 2];
        for (int i = 0; i < peliculas.length; i++) {
            nuevo[i] = peliculas[i];
        }
        System.out.println("   (el arreglo de peliculas crecio de " + peliculas.length
                + " a " + nuevo.length + " espacios)");
        // El arreglo viejo se queda sin referencia y lo borra el Garbage Collector
        peliculas = nuevo;
    }

    public void mostrarPeliculas() {
        if (cantPeliculas == 0) {
            System.out.println("No hay peliculas en el catalogo");
            return;
        }
        System.out.println("=== PELICULAS (" + cantPeliculas + ") ===");
        for (int i = 0; i < cantPeliculas; i++) {
            peliculas[i].mostrar();
        }
    }

   
    public int buscarPorTitulo(String titulo) {
        for (int i = 0; i < cantPeliculas; i++) {
            if (peliculas[i].getTitulo().equalsIgnoreCase(titulo)) {
                return i;
            }
        }
        return -1;
    }

   
    public int buscarPorTituloRecursivo(String titulo) {
        return buscarRecursivo(titulo, 0);
    }

    private int buscarRecursivo(String titulo, int indice) {
        if (indice >= cantPeliculas) {
            return -1; // caso base: llego al final y no la encontro
        }
        if (peliculas[indice].getTitulo().equalsIgnoreCase(titulo)) {
            return indice; // caso base: encontrada
        }
        return buscarRecursivo(titulo, indice + 1); // llamada recursiva
    }

  
    public void mostrarOrdenadasPorCalificacion() {
        if (cantPeliculas == 0) {
            System.out.println("No hay peliculas en el catalogo");
            return;
        }
        
        Pelicula[] copia = new Pelicula[cantPeliculas];
        for (int i = 0; i < cantPeliculas; i++) {
            copia[i] = peliculas[i];
        }

       
        for (int i = 0; i < cantPeliculas - 1; i++) {
            for (int j = 0; j < cantPeliculas - 1 - i; j++) {
                if (copia[j].getCalificacion() < copia[j + 1].getCalificacion()) {
                    Pelicula temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                }
            }
        }

        System.out.println("=== TOP PELICULAS POR CALIFICACION (Ordenamiento Burbuja) ===");
        for (int i = 0; i < cantPeliculas; i++) {
            System.out.print("#" + (i + 1) + " ");
            copia[i].mostrar();
        }
    }

    public int buscarPorId(int id) {
        for (int i = 0; i < cantPeliculas; i++) {
            if (peliculas[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

   
    public void mostrarPorGenero(String genero) {
        int encontradas = 0;
        for (int i = 0; i < cantPeliculas; i++) {
            if (peliculas[i].getGenero().equalsIgnoreCase(genero)) {
                peliculas[i].mostrar();
                encontradas++;
            }
        }
        if (encontradas == 0) {
            System.out.println("No hay peliculas del genero " + genero);
        }
    }

   
    public boolean eliminarPelicula(int id) {
        int pos = buscarPorId(id);
        if (pos == -1) {
            return false;
        }
        for (int i = pos; i < cantPeliculas - 1; i++) {
            peliculas[i] = peliculas[i + 1];
        }
        peliculas[cantPeliculas - 1] = null; // quitamos la referencia repetida
        cantPeliculas--;
        return true;
    }

    public Pelicula getPelicula(int posicion) {
        if (posicion < 0 || posicion >= cantPeliculas) {
            throw new RuntimeException("La posicion " + posicion + " no es valida");
        }
        return peliculas[posicion];
    }

    
    public int siguienteIdPelicula() {
        int mayor = 0;
        for (int i = 0; i < cantPeliculas; i++) {
            if (peliculas[i].getId() > mayor) {
                mayor = peliculas[i].getId();
            }
        }
        return mayor + 1;
    }

    public int getCantPeliculas() {
        return cantPeliculas;
    }

    public int getCapacidadPeliculas() {
        return peliculas.length;
    }

    // ===================== SERIES =====================

    public void agregarSerie(Serie s) {
        if (cantSeries == series.length) {
            Serie[] nuevo = new Serie[series.length * 2];
            for (int i = 0; i < series.length; i++) {
                nuevo[i] = series[i];
            }
            series = nuevo;
        }
        series[cantSeries] = s;
        cantSeries++;
    }

    public void mostrarSeries() {
        if (cantSeries == 0) {
            System.out.println("No hay series en el catalogo");
            return;
        }
        System.out.println("=== SERIES (" + cantSeries + ") ===");
        for (int i = 0; i < cantSeries; i++) {
            series[i].mostrar();
        }
    }

    public Serie buscarSeriePorId(int id) {
        for (int i = 0; i < cantSeries; i++) {
            if (series[i].getId() == id) {
                return series[i];
            }
        }
        return null;
    }

    public int getCantSeries() {
        return cantSeries;
    }
}
