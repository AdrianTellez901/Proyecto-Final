package netflix_edd;

import java.util.Scanner;

public class NETFLIX_EDD {

    static Scanner scanner = new Scanner(System.in);
    static Catalogo catalogo = new Catalogo();
    static ListaPerfiles perfiles = new ListaPerfiles();
    static NodoPerfil perfilActual = null;

    static Reproductor reproductor = new Reproductor();
    static ColaVerDespues colaVerDespues = new ColaVerDespues();
    static PilaHistorial pilaHistorial = new PilaHistorial();
    static Calificaciones calificaciones = new Calificaciones(ListaPerfiles.MAX_PERFILES, 10);
    static Estadisticas estadisticas = new Estadisticas(ListaPerfiles.MAX_PERFILES);
    static ArbolPeliculas arbolPeliculas = new ArbolPeliculas();

    public static void main(String[] args) {
        cargarDatos();
        elegirPerfil();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opcion: ");
            System.out.println();
            switch (opcion) {
                case 1:
                    verPeliculas();
                    break;
                case 2:
                    agregarPelicula();
                    break;
                case 3:
                    buscarPelicula();
                    break;
                case 4:
                    verPorGenero();
                    break;
                case 5:
                    eliminarPelicula();
                    break;
                case 6:
                    catalogo.mostrarOrdenadasPorCalificacion();
                    break;
                case 7:
                    arbolPeliculas.imprimirInOrden();
                    break;
                case 8:
                    catalogo.mostrarSeries();
                    break;
                case 9:
                    verEpisodios();
                    break;
                case 10:
                    reproducirContenido();
                    break;
                case 11:
                    menuVerDespues();
                    break;
                case 12:
                    menuHistorial();
                    break;
                case 13:
                    menuCalificaciones();
                    break;
                case 14:
                    estadisticas.mostrarResumen(perfiles);
                    break;
                case 15:
                    verConteoRecursivoEstructuras();
                    break;
                case 16:
                    verPerfiles();
                    break;
                case 17:
                    agregarPerfil();
                    break;
                case 18:
                    eliminarPerfil();
                    break;
                case 19:
                    elegirPerfil();
                    break;
                case 0:
                    System.out.println("Hasta luego, " + perfilActual.getNombre() + "!");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
            System.out.println();
        } while (opcion != 0);

        scanner.close();
    }

    // ===================== MENU =====================

    public static void mostrarMenu() {
        System.out.println("====================================================");
        System.out.println("   NETFLIX EDD  |  Perfil activo: " + perfilActual.getNombre());
        System.out.println("====================================================");
        System.out.println(" CATALOGO DE PELICULAS");
        System.out.println("  1. Ver catalogo de peliculas");
        System.out.println("  2. Agregar pelicula");
        System.out.println("  3. Buscar pelicula (Recursiva y ABB)");
        System.out.println("  4. Ver por genero");
        System.out.println("  5. Eliminar pelicula");
        System.out.println("  6. Top peliculas por calificacion (Burbuja)");
        System.out.println("  7. Catalogo alfabetico A-Z (Arbol Binario InOrden)");
        System.out.println(" SERIES Y REPRODUCCION");
        System.out.println("  8. Ver series (duracion recursiva)");
        System.out.println("  9. Ver episodios de una serie");
        System.out.println(" 10. Reproducir pelicula o serie (Lista Doble)");
        System.out.println(" MI LISTA, HISTORIAL Y ESTADISTICAS");
        System.out.println(" 11. Mi Lista / Ver despues (Cola FIFO)");
        System.out.println(" 12. Historial de reproduccion (Pila LIFO)");
        System.out.println(" 13. Calificar pelicula y ver Matriz / MCD");
        System.out.println(" 14. Estadisticas de reproduccion (Matriz 3D)");
        System.out.println(" 15. Conteo recursivo de nodos en estructuras");
        System.out.println(" PERFILES");
        System.out.println(" 16. Ver perfiles (Lista Simple)");
        System.out.println(" 17. Agregar perfil");
        System.out.println(" 18. Eliminar perfil");
        System.out.println(" 19. Cambiar de perfil");
        System.out.println("  0. Salir");
    }

    // ===================== PELICULAS =====================

    public static void verPeliculas() {
        if (perfilActual.isInfantil()) {
            System.out.println("=== PELICULAS INFANTILES ===");
            catalogo.mostrarPorGenero("Infantil");
        } else {
            catalogo.mostrarPeliculas();
        }
        System.out.println("(espacios usados: " + catalogo.getCantPeliculas()
                + " de " + catalogo.getCapacidadPeliculas() + ")");
    }

    public static void agregarPelicula() {
        System.out.println("=== AGREGAR PELICULA ===");
        String titulo = leerTexto("Titulo: ");
        if (catalogo.buscarPorTituloRecursivo(titulo) != -1) {
            System.out.println("Esa pelicula ya existe en el catalogo");
            return;
        }
        String genero = leerTexto("Genero: ");
        int anio = leerEnteroEnRango("Anio: ", 1900, 2030);
        int duracion = leerEnteroEnRango("Duracion (min): ", 1, 600);
        int calif = leerEnteroEnRango("Calificacion (1 a 5): ", 1, 5);

        int id = catalogo.siguienteIdPelicula();
        Pelicula nueva = new Pelicula(id, titulo, genero, anio, duracion, calif);
        catalogo.agregarPelicula(nueva);
        arbolPeliculas.insertar(nueva);
        System.out.println("Pelicula agregada al arreglo y al arbol binario con id " + id);
    }

    public static void buscarPelicula() {
        String titulo = leerTexto("Titulo a buscar: ");
        // 1. Busqueda recursiva en el arreglo
        int pos = catalogo.buscarPorTituloRecursivo(titulo);
        // 2. Busqueda recursiva en el Arbol Binario de Busqueda
        Pelicula enArbol = arbolPeliculas.buscar(titulo);

        if (pos == -1 || enArbol == null) {
            System.out.println("No se encontro \"" + titulo + "\"");
        } else {
            System.out.println("Encontrada por busqueda recursiva en posicion [" + pos + "] y en el ABB:");
            enArbol.mostrar();
        }
    }

    public static void verPorGenero() {
        String genero = leerTexto("Genero (Accion, Comedia, Drama, Terror, Infantil...): ");
        catalogo.mostrarPorGenero(genero);
    }

    public static void eliminarPelicula() {
        catalogo.mostrarPeliculas();
        int id = leerEntero("Id de la pelicula a eliminar: ");
        if (catalogo.eliminarPelicula(id)) {
            arbolPeliculas.reconstruirDesdeCatalogo(catalogo);
            System.out.println("Pelicula eliminada del arreglo y del arbol binario");
        } else {
            System.out.println("No existe una pelicula con id " + id);
        }
    }

    // ===================== SERIES Y REPRODUCTOR =====================

    public static void verEpisodios() {
        catalogo.mostrarSeries();
        int id = leerEntero("Id de la serie: ");
        Serie s = catalogo.buscarSeriePorId(id);
        if (s == null) {
            System.out.println("No existe una serie con id " + id);
        } else {
            System.out.println();
            s.mostrarEpisodios();
        }
    }

    public static void reproducirContenido() {
        System.out.println("=== REPRODUCTOR ===");
        System.out.println(" 1. Reproducir una Pelicula");
        System.out.println(" 2. Reproducir una Serie (Navegacion Lista Doble)");
        int tipo = leerEnteroEnRango("Elige tipo: ", 1, 2);
        int dia = leerEnteroEnRango("Dia de reproduccion (0=Lun, 1=Mar, 2=Mie, 3=Jue, 4=Vie, 5=Sab, 6=Dom): ", 0, 6);
        int idxPerfil = perfiles.obtenerIndice(perfilActual.getNombre());

        if (tipo == 1) {
            verPeliculas();
            int id = leerEntero("Id de la pelicula a ver: ");
            int pos = catalogo.buscarPorId(id);
            if (pos == -1) {
                System.out.println("No existe esa pelicula.");
                return;
            }
            Pelicula p = catalogo.getPelicula(pos);
            if (perfilActual.isInfantil() && !p.getGenero().equalsIgnoreCase("Infantil")) {
                System.out.println("Contenido restringido para perfil infantil.");
                return;
            }
            System.out.println(">> Reproduciendo pelicula: " + p.getTitulo() + " (" + p.getDuracion() + " min)...");
            pilaHistorial.push(perfilActual.getNombre(), p.getTitulo(), "Pelicula (" + p.getDuracion() + " min)");
            estadisticas.registrarMinutos(idxPerfil, dia, 0, p.getDuracion());
            System.out.println("Guardado en el historial (Pila LIFO) y en estadisticas 3D.");
        } else {
            catalogo.mostrarSeries();
            int id = leerEntero("Id de la serie a reproducir: ");
            Serie s = catalogo.buscarSeriePorId(id);
            if (s == null) {
                System.out.println("No existe esa serie.");
                return;
            }
            if (perfilActual.isInfantil() && !s.getGenero().equalsIgnoreCase("Infantil")) {
                System.out.println("Contenido restringido para perfil infantil.");
                return;
            }
            reproductor.cargarSerie(s);
            if (reproductor.estaVacio()) {
                System.out.println("La serie aun no tiene episodios disponibles.");
                return;
            }
            navegarReproductorSerie(s, idxPerfil, dia);
        }
    }

    private static void navegarReproductorSerie(Serie s, int idxPerfil, int dia) {
        int op;
        do {
            NodoEpisodio actual = reproductor.getActual();
            reproductor.mostrarActual();
            // Registra el episodio visto en la Pila de Historial y Estadisticas 3D
            Episodio ep = actual.getEpisodio();
            pilaHistorial.push(perfilActual.getNombre(), s.getTitulo(),
                    "T" + actual.getTemporada() + ":Ep." + ep.getNumero() + " " + ep.getTitulo());
            estadisticas.registrarMinutos(idxPerfil, dia, 1, ep.getDuracion());

            System.out.println("Controles Lista Doble: [1] Siguiente episodio  [2] Episodio anterior  [3] Ver enlaces  [0] Detener");
            op = leerEnteroEnRango("Accion: ", 0, 3);
            if (op == 1) {
                if (!reproductor.siguiente()) {
                    System.out.println("Ya estas en el ultimo episodio de la serie.");
                }
            } else if (op == 2) {
                if (!reproductor.anterior()) {
                    System.out.println("Ya estas en el primer episodio de la serie.");
                }
            } else if (op == 3) {
                reproductor.imprimirEnlaces();
            }
        } while (op != 0);
    }

    // ===================== COLA FIFO: VER DESPUES =====================

    public static void menuVerDespues() {
        System.out.println("=== MI LISTA / VER DESPUES (Cola FIFO) ===");
        System.out.println(" 1. Ver cola actual");
        System.out.println(" 2. Agregar pelicula a la cola");
        System.out.println(" 3. Agregar serie a la cola");
        System.out.println(" 4. Reproducir siguiente de la cola (Desencolar / Poll)");
        int op = leerEnteroEnRango("Opcion: ", 1, 4);

        switch (op) {
            case 1:
                colaVerDespues.imprimir();
                break;
            case 2:
                catalogo.mostrarPeliculas();
                int idP = leerEntero("Id de pelicula: ");
                int pos = catalogo.buscarPorId(idP);
                if (pos == -1) {
                    System.out.println("Pelicula no encontrada.");
                } else {
                    Pelicula p = catalogo.getPelicula(pos);
                    if (colaVerDespues.agregar(p.getId(), p.getTitulo(), "Pelicula")) {
                        System.out.println("Agregada al final de la cola: " + p.getTitulo());
                    } else {
                        System.out.println("Esa pelicula ya esta en tu lista.");
                    }
                }
                break;
            case 3:
                catalogo.mostrarSeries();
                int idS = leerEntero("Id de serie: ");
                Serie s = catalogo.buscarSeriePorId(idS);
                if (s == null) {
                    System.out.println("Serie no encontrada.");
                } else {
                    if (colaVerDespues.agregar(s.getId(), s.getTitulo(), "Serie")) {
                        System.out.println("Agregada al final de la cola: " + s.getTitulo());
                    } else {
                        System.out.println("Esa serie ya esta en tu lista.");
                    }
                }
                break;
            case 4:
                NodoContenido sig = colaVerDespues.sacarSiguiente();
                if (sig == null) {
                    System.out.println("La cola esta vacia.");
                } else {
                    System.out.println(">> Sacando del frente de la cola y reproduciendo: ["
                            + sig.getTipo() + "] " + sig.getTitulo());
                    pilaHistorial.push(perfilActual.getNombre(), sig.getTitulo(),
                            sig.getTipo() + " (desde Mi Lista)");
                }
                break;
        }
    }

    // ===================== PILA LIFO: HISTORIAL =====================

    public static void menuHistorial() {
        System.out.println("=== HISTORIAL DE REPRODUCCION (Pila LIFO) ===");
        System.out.println(" 1. Ver historial reciente (Cima -> Fondo, Recursivo)");
        System.out.println(" 2. Ver historial cronologico (Fondo -> Cima, Recursivo)");
        System.out.println(" 3. Eliminar ultima reproduccion (Pop)");
        int op = leerEnteroEnRango("Opcion: ", 1, 3);

        if (op == 1) {
            pilaHistorial.mostrarRecursivo();
        } else if (op == 2) {
            pilaHistorial.mostrarOrdenCronologicoRecursivo();
        } else {
            NodoHistorial borrado = pilaHistorial.pop();
            if (borrado == null) {
                System.out.println("El historial ya esta vacio.");
            } else {
                System.out.println("Se elimino de la cima: " + borrado.getTitulo()
                        + " (" + borrado.getDetalle() + ")");
            }
        }
    }

    // ===================== MATRIZ 2D + MCD =====================

    public static void menuCalificaciones() {
        System.out.println("=== CALIFICACIONES Y PROPORCION LIKES/DISLIKES (MCD) ===");
        System.out.println(" 1. Ver matriz de calificaciones y proporciones MCD");
        System.out.println(" 2. Calificar una pelicula (1 a 5 estrellas)");
        int op = leerEnteroEnRango("Opcion: ", 1, 2);

        if (op == 1) {
            calificaciones.mostrarMatriz(perfiles, catalogo);
        } else {
            catalogo.mostrarPeliculas();
            int id = leerEntero("Id de la pelicula a calificar: ");
            int pos = catalogo.buscarPorId(id);
            if (pos == -1) {
                System.out.println("Pelicula no encontrada.");
                return;
            }
            int estrellas = leerEnteroEnRango("Estrellas (1 a 5): ", 1, 5);
            int idxPerfil = perfiles.obtenerIndice(perfilActual.getNombre());
            calificaciones.calificar(idxPerfil, pos, estrellas);
            System.out.println("Calificacion registrada para " + perfilActual.getNombre() + ".");
            System.out.println("Proporcion Likes:Dislikes simplificada: "
                    + calificaciones.obtenerProporcionSimplificada(pos));
        }
    }

    // ===================== CONTEO RECURSIVO DE NODOS =====================

    public static void verConteoRecursivoEstructuras() {
        System.out.println("=== CONTEO RECURSIVO DE NODOS EN TODAS LAS ESTRUCTURAS ===");
        System.out.println(" - Lista Simple (Perfiles):          " + perfiles.contarNodosRecursivo() + " nodos");
        System.out.println(" - Cola FIFO (Ver despues):          " + colaVerDespues.contarNodos() + " nodos");
        System.out.println(" - Pila LIFO (Historial):            " + pilaHistorial.contarNodos() + " nodos");
        System.out.println(" - Arbol Binario (Peliculas ABB):    " + arbolPeliculas.contarNodos() + " nodos");
        System.out.println(" - Lista Doble (Reproductor actual): " + reproductor.contarNodos() + " nodos");
    }

    // ===================== PERFILES =====================

    public static void verPerfiles() {
        System.out.println("=== PERFILES (" + perfiles.longitud() + " de "
                + ListaPerfiles.MAX_PERFILES + ") ===");
        perfiles.imprimir();
        System.out.println();
        System.out.println("Asi se ve la lista enlazada:");
        perfiles.imprimirEnlaces();
    }

    public static void agregarPerfil() {
        if (perfiles.longitud() >= ListaPerfiles.MAX_PERFILES) {
            System.out.println("Ya tienes el maximo de " + ListaPerfiles.MAX_PERFILES + " perfiles");
            return;
        }
        String nombre = leerTexto("Nombre del perfil: ");
        int resp = leerEnteroEnRango("Es infantil? (1 = si, 2 = no): ", 1, 2);
        if (perfiles.agregar(nombre, resp == 1)) {
            System.out.println("Perfil agregado");
        } else {
            System.out.println("Ya existe un perfil con ese nombre");
        }
    }

    public static void eliminarPerfil() {
        if (perfiles.longitud() == 1) {
            System.out.println("No puedes borrar el unico perfil de la cuenta");
            return;
        }
        perfiles.imprimir();
        String nombre = leerTexto("Nombre del perfil a eliminar: ");
        if (perfilActual.getNombre().equalsIgnoreCase(nombre)) {
            System.out.println("No puedes borrar el perfil que estas usando");
            return;
        }
        if (perfiles.eliminar(nombre)) {
            System.out.println("Perfil eliminado");
        } else {
            System.out.println("No existe ese perfil");
        }
    }

    public static void elegirPerfil() {
        System.out.println("=== QUIEN ESTA VIENDO? ===");
        perfiles.imprimir();
        int num = leerEnteroEnRango("Elige tu perfil: ", 1, perfiles.longitud());
        perfilActual = perfiles.obtenerEn(num - 1);
        System.out.println("Bienvenido, " + perfilActual.getNombre() + "!");
        System.out.println();
    }

    // ===================== LECTURA CON VALIDACION =====================

    public static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            } catch (Exception e) {
                scanner.nextLine();
                System.out.println("Debes ingresar un numero entero valido");
            }
        }
    }

    public static int leerEnteroEnRango(String mensaje, int min, int max) {
        int valor = leerEntero(mensaje);
        while (valor < min || valor > max) {
            System.out.println("El numero debe estar entre " + min + " y " + max);
            valor = leerEntero(mensaje);
        }
        return valor;
    }

    public static String leerTexto(String mensaje) {
        String texto = "";
        while (texto.trim().length() == 0) {
            System.out.print(mensaje);
            texto = scanner.nextLine();
        }
        return texto.trim();
    }

    // ===================== DATOS DE EJEMPLO =====================

    public static void cargarDatos() {
        // Perfiles (Lista Simple)
        perfiles.agregar("Eduardo", false);
        perfiles.agregar("Invitado", false);
        perfiles.agregar("Ninos", true);

        // Peliculas (Arreglo dinamico + Arbol Binario de Busqueda)
        System.out.println("Cargando catalogo...");
        Pelicula[] iniciales = {
            new Pelicula(1, "Interestelar", "Ciencia ficcion", 2014, 169, 5),
            new Pelicula(2, "Coco", "Infantil", 2017, 105, 5),
            new Pelicula(3, "El Conjuro", "Terror", 2013, 112, 4),
            new Pelicula(4, "Toy Story", "Infantil", 1995, 81, 5),
            new Pelicula(5, "Rapidos y Furiosos", "Accion", 2001, 106, 3),
            new Pelicula(6, "Que paso ayer?", "Comedia", 2009, 100, 4),
            new Pelicula(7, "El Padrino", "Drama", 1972, 175, 5)
        };
        for (int i = 0; i < iniciales.length; i++) {
            catalogo.agregarPelicula(iniciales[i]);
            arbolPeliculas.insertar(iniciales[i]);
        }

        // Series (Matriz irregular de episodios)
        Serie s1 = new Serie(1, "Stranger Things", "Ciencia ficcion", new int[]{4, 3});
        s1.agregarEpisodio(1, 1, "La desaparicion de Will", 48);
        s1.agregarEpisodio(1, 2, "La loca de la calle Maple", 55);
        s1.agregarEpisodio(1, 3, "Todo esta bien", 51);
        s1.agregarEpisodio(1, 4, "El cuerpo", 50);
        s1.agregarEpisodio(2, 1, "MADMAX", 48);
        s1.agregarEpisodio(2, 2, "Dulce o truco", 56);
        catalogo.agregarSerie(s1);

        Serie s2 = new Serie(2, "La Casa de Papel", "Accion", new int[]{2, 3, 2});
        s2.agregarEpisodio(1, 1, "Efectuar lo acordado", 47);
        s2.agregarEpisodio(1, 2, "Imprudencias letales", 41);
        s2.agregarEpisodio(2, 1, "Lo que se hace por amor", 44);
        s2.agregarEpisodio(2, 2, "Cuestion de eficacia", 45);
        s2.agregarEpisodio(2, 3, "El dia de la marmota", 43);
        s2.agregarEpisodio(3, 1, "Hemos vuelto", 50);
        s2.agregarEpisodio(3, 2, "Aikido", 46);
        catalogo.agregarSerie(s2);

        Serie s3 = new Serie(3, "Bluey", "Infantil", new int[]{5});
        s3.agregarEpisodio(1, 1, "La Magia del Xilofono", 7);
        s3.agregarEpisodio(1, 2, "Hospital", 7);
        s3.agregarEpisodio(1, 3, "Keepy Uppy", 7);
        s3.agregarEpisodio(1, 4, "Papa Robot", 7);
        s3.agregarEpisodio(1, 5, "Ponis", 7);
        catalogo.agregarSerie(s3);

        // Datos precargados para Cola FIFO, Pila Historial, Calificaciones/MCD y Estadisticas 3D
        colaVerDespues.agregar(1, "Interestelar", "Pelicula");
        colaVerDespues.agregar(1, "Stranger Things", "Serie");
        colaVerDespues.agregar(7, "El Padrino", "Pelicula");

        pilaHistorial.push("Eduardo", "Interestelar", "Pelicula (169 min)");
        pilaHistorial.push("Eduardo", "Stranger Things", "T1:Ep.1 La desaparicion de Will");
        pilaHistorial.push("Ninos", "Coco", "Pelicula (105 min)");

        // Calificaciones y votos Likes/Dislikes iniciales para demostrar Matriz 2D y MCD
        calificaciones.calificar(0, 0, 5); // Eduardo -> Interestelar (5)
        calificaciones.calificar(1, 0, 5); // Invitado -> Interestelar (5)
        calificaciones.registrarVoto(0, true);
        calificaciones.registrarVoto(0, true);
        calificaciones.registrarVoto(0, false);
        calificaciones.registrarVoto(0, false); // 4 likes : 2 dislikes -> simplifica a 2:1 (MCD=2)

        calificaciones.calificar(0, 4, 2); // Eduardo -> Rapidos y Furiosos (2)
        calificaciones.calificar(1, 4, 4); // Invitado -> Rapidos y Furiosos (4)
        calificaciones.calificar(2, 1, 5); // Ninos -> Coco (5)

        // Estadisticas 3D iniciales [perfil][dia][tipo]
        estadisticas.registrarMinutos(0, 4, 0, 169); // Eduardo, Viernes, Pelicula
        estadisticas.registrarMinutos(0, 5, 1, 103); // Eduardo, Sabado, Serie
        estadisticas.registrarMinutos(2, 6, 0, 105); // Ninos, Domingo, Pelicula
    }
}
