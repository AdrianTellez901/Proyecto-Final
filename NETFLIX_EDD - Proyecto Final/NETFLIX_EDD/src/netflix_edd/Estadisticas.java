package netflix_edd;


public class Estadisticas {

    private int[][][] minutos;
    private static final String[] DIAS = {"Lun", "Mar", "Mie", "Jue", "Vie", "Sab", "Dom"};
    private static final String[] TIPOS = {"Peliculas", "Series"};

    public Estadisticas(int maxPerfiles) {
        minutos = new int[maxPerfiles][7][2];
    }

    // Registra minutos vistos en la celda [idxPerfil][dia][tipo]
    public void registrarMinutos(int idxPerfil, int dia, int tipo, int mins) {
        if (idxPerfil >= 0 && idxPerfil < minutos.length
                && dia >= 0 && dia < 7
                && tipo >= 0 && tipo < 2) {
            minutos[idxPerfil][dia][tipo] += mins;
        }
    }

    public int totalPorPerfil(int idxPerfil) {
        int total = 0;
        for (int d = 0; d < 7; d++) {
            for (int t = 0; t < 2; t++) {
                total += minutos[idxPerfil][d][t];
            }
        }
        return total;
    }

    public void mostrarResumen(ListaPerfiles perfiles) {
        System.out.println("=== ESTADISTICAS 3D DE REPRODUCCION [Perfil][Dia][Tipo] ===");
        for (int p = 0; p < perfiles.longitud(); p++) {
            String nombre = perfiles.obtenerEn(p).getNombre();
            System.out.println("\nPerfil: " + nombre + " (Total semanal: " + totalPorPerfil(p) + " min)");
            System.out.println("  Dia  | Peliculas (min) | Series (min) | Total dia");
            System.out.println("  -----+-----------------+--------------+----------");
            for (int d = 0; d < 7; d++) {
                int minPeli = minutos[p][d][0];
                int minSerie = minutos[p][d][1];
                System.out.println(String.format("  %-4s |       %4d      |     %4d     |   %4d",
                        DIAS[d], minPeli, minSerie, (minPeli + minSerie)));
            }
        }
    }

    public String getNombreDia(int dia) {
        if (dia >= 0 && dia < 7) {
            return DIAS[dia];
        }
        return "Lun";
    }
}
