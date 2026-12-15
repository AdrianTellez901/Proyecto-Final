package netflix_edd;


public class PilaHistorial {

    private NodoHistorial cima;
    private int tama;

    public PilaHistorial() {
        cima = null;
        tama = 0;
    }

    public void push(String perfil, String titulo, String detalle) {
        NodoHistorial nuevo = new NodoHistorial(perfil, titulo, detalle);
        nuevo.setSiguiente(cima);
        cima = nuevo;
        tama++;
    }

    public NodoHistorial pop() {
        if (cima == null) {
            return null;
        }
        NodoHistorial sacado = cima;
        cima = cima.getSiguiente();
        sacado.setSiguiente(null);
        tama--;
        return sacado;
    }

    public NodoHistorial peek() {
        return cima;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int longitud() {
        return tama;
    }

    public void mostrarRecursivo() {
        if (cima == null) {
            System.out.println("El historial de reproduccion esta vacio.");
            return;
        }
        System.out.println("=== HISTORIAL DE REPRODUCCION (Pila LIFO - Recorrido Recursivo) ===");
        imprimirDesdeCimaRec(cima, 1);
    }

    private void imprimirDesdeCimaRec(NodoHistorial nodo, int nivel) {
        if (nodo == null) {
            return; // caso base
        }
        String marca = (nivel == 1) ? " <-- MAS RECIENTE (CIMA)" : "";
        System.out.println(" " + nivel + ". [" + nodo.getPerfil() + "] "
                + nodo.getTitulo() + " - " + nodo.getDetalle() + marca);
        imprimirDesdeCimaRec(nodo.getSiguiente(), nivel + 1); // llamada recursiva
    }

    public void mostrarOrdenCronologicoRecursivo() {
        if (cima == null) {
            System.out.println("El historial esta vacio.");
            return;
        }
        System.out.println("=== HISTORIAL CRONOLOGICO (Antiguo -> Reciente) ===");
        imprimirInversoRec(cima);
    }

    private void imprimirInversoRec(NodoHistorial nodo) {
        if (nodo == null) {
            return;
        }
        imprimirInversoRec(nodo.getSiguiente()); // primero baja hasta el fondo
        System.out.println(" - [" + nodo.getPerfil() + "] " + nodo.getTitulo() + " (" + nodo.getDetalle() + ")");
    }

    public int contarNodos() {
        return contarRec(cima);
    }

    private int contarRec(NodoHistorial nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarRec(nodo.getSiguiente());
    }
}
