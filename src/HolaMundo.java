
// Nodo de una lista simplemente enlazada
class Nodo {
    int valor;
    Nodo siguiente;

    Nodo(int v) {
        valor = v;
        siguiente = null;
    }
}

// Implementación simple de lista simplemente enlazada
class ListaEnlazada {
    private Nodo cabeza;

    public ListaEnlazada() {
        cabeza = null;
    }

    // Agregar al final
    public void agregar(int valor) {
        Nodo nuevo = new Nodo(valor);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    // Imprimir la lista
    public void imprimir() {
        Nodo actual = cabeza;
        System.out.print("[");
        while (actual != null) {
            System.out.print(actual.valor);
            actual = actual.siguiente;
            if (actual != null) System.out.print(", ");
        }
        System.out.println("]");
    }
}

public class HolaMundo {
    public static void main(String[] args) {
        System.out.println("Hola Mundo — Lista simplemente enlazada (ejemplo):");
        ListaEnlazada lista = new ListaEnlazada();

        // Agregamos algunos números
        lista.agregar(10);
        lista.agregar(20);
        lista.agregar(30);

        // Imprimimos la lista paso a paso
        System.out.println("Contenido de la lista:");
        lista.imprimir(); // Output esperado: [10, 20, 30]
    }
}
