package netflix_edd;


public class Calificaciones {

    private int[][] matriz; 
    private int[] likes;    
    private int[] dislikes; 

    public Calificaciones(int maxPerfiles, int capacidadPeliculas) {
        matriz = new int[maxPerfiles][capacidadPeliculas];
        likes = new int[capacidadPeliculas];
        dislikes = new int[capacidadPeliculas];
    }

   
    private void asegurarCapacidad(int idxPelicula) {
        if (idxPelicula >= matriz[0].length) {
            int nuevoTam = Math.max(matriz[0].length * 2, idxPelicula + 1);
            int[][] nuevaMatriz = new int[matriz.length][nuevoTam];
            int[] nuevosLikes = new int[nuevoTam];
            int[] nuevosDislikes = new int[nuevoTam];

            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[0].length; j++) {
                    nuevaMatriz[i][j] = matriz[i][j];
                }
            }
            for (int j = 0; j < likes.length; j++) {
                nuevosLikes[j] = likes[j];
                nuevosDislikes[j] = dislikes[j];
            }
            matriz = nuevaMatriz;
            likes = nuevosLikes;
            dislikes = nuevosDislikes;
        }
    }

    public void calificar(int idxPerfil, int idxPelicula, int estrellas) {
        asegurarCapacidad(idxPelicula);
        matriz[idxPerfil][idxPelicula] = estrellas;
        if (estrellas >= 4) {
            likes[idxPelicula]++;
        } else if (estrellas <= 2) {
            dislikes[idxPelicula]++;
        }
    }

    public void registrarVoto(int idxPelicula, boolean esLike) {
        asegurarCapacidad(idxPelicula);
        if (esLike) {
            likes[idxPelicula]++;
        } else {
            dislikes[idxPelicula]++;
        }
    }

    
    public int calcularMCD(int a, int b) {
        if (b == 0) {
            return a;
        }
        return calcularMCD(b, a % b);
    }

    
    public String obtenerProporcionSimplificada(int idxPelicula) {
        asegurarCapacidad(idxPelicula);
        int l = likes[idxPelicula];
        int d = dislikes[idxPelicula];
        if (l == 0 && d == 0) {
            return "Sin votos (0:0)";
        }
        if (d == 0) {
            return l + ":0 (100% likes)";
        }
        if (l == 0) {
            return "0:" + d + " (0% likes)";
        }
        int mcd = calcularMCD(l, d);
        return (l / mcd) + ":" + (d / mcd) + " (raw " + l + ":" + d + ", MCD=" + mcd + ")";
    }

    public double promedioPelicula(int idxPelicula, int totalPerfiles) {
        asegurarCapacidad(idxPelicula);
        int suma = 0;
        int conteo = 0;
        for (int i = 0; i < totalPerfiles; i++) {
            if (matriz[i][idxPelicula] > 0) {
                suma += matriz[i][idxPelicula];
                conteo++;
            }
        }
        if (conteo == 0) {
            return 0.0;
        }
        return (double) suma / conteo;
    }

    public void mostrarMatriz(ListaPerfiles perfiles, Catalogo catalogo) {
        int numPerfiles = perfiles.longitud();
        int numPeliculas = catalogo.getCantPeliculas();
        asegurarCapacidad(numPeliculas);

        System.out.println("=== MATRIZ DE CALIFICACIONES POR PERFIL (0 = sin calificar) ===");
        System.out.print(String.format("%-14s", "Perfil \\ Peli"));
        for (int j = 0; j < numPeliculas; j++) {
            String tit = catalogo.getPelicula(j).getTitulo();
            if (tit.length() > 10) {
                tit = tit.substring(0, 10);
            }
            System.out.print(String.format(" | %-10s", tit));
        }
        System.out.println();

        for (int i = 0; i < numPerfiles; i++) {
            String nombre = perfiles.obtenerEn(i).getNombre();
            System.out.print(String.format("%-14s", nombre));
            for (int j = 0; j < numPeliculas; j++) {
                System.out.print(String.format(" |     %d     ", matriz[i][j]));
            }
            System.out.println();
        }

        System.out.println("\n=== PROPORCION LIKES / DISLIKES (Simplificada con MCD) ===");
        for (int j = 0; j < numPeliculas; j++) {
            Pelicula p = catalogo.getPelicula(j);
            double prom = promedioPelicula(j, numPerfiles);
            System.out.println(" - " + p.getTitulo() + " | Promedio usuarios: "
                    + String.format("%.1f", prom) + " | Likes:Dislikes = "
                    + obtenerProporcionSimplificada(j));
        }
    }
}
