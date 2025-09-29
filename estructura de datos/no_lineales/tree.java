
class Nodo {
    int valor;
    Nodo izquierda, derecha;

    public Nodo(int valor) {
        this.valor = valor;
        izquierda = derecha = null;
    }
}


class ArbolBinario {
    Nodo raiz;

    public ArbolBinario() {
        raiz = null;
    }

    public void insertar(int valor) {
        raiz = insertarRec(raiz, valor);
    }

    private Nodo insertarRec(Nodo raiz, int valor) {
        if (raiz == null) {
            raiz = new Nodo(valor);
            return raiz;
        }
        if (valor < raiz.valor) {
            raiz.izquierda = insertarRec(raiz.izquierda, valor);
        } else if (valor > raiz.valor) {
            raiz.derecha = insertarRec(raiz.derecha, valor);
        }
        return raiz;
    }

    public void enOrden(Nodo raiz) {
        if (raiz != null) {
            enOrden(raiz.izquierda);
            System.out.print(raiz.valor + " ");
            enOrden(raiz.derecha);
        }
    }

    public void preOrden(Nodo raiz) {
        if (raiz != null) {
            System.out.print(raiz.valor + " ");
            preOrden(raiz.izquierda);
            preOrden(raiz.derecha);
        }
    }

    public void postOrden(Nodo raiz) {
        if (raiz != null) {
            postOrden(raiz.izquierda);
            postOrden(raiz.derecha);
            System.out.print(raiz.valor + " ");
        }
    }
}

public class tree {
    public static void main(String[] args) {
        ArbolBinario arbol = new ArbolBinario();

        arbol.insertar(50);
        arbol.insertar(30);
        arbol.insertar(70);
        arbol.insertar(20);
        arbol.insertar(40);
        arbol.insertar(60);
        arbol.insertar(80);

        System.out.println("Recorrido en Orden:");
        arbol.enOrden(arbol.raiz);

        System.out.println("\nRecorrido en PreOrden:");
        arbol.preOrden(arbol.raiz);

        System.out.println("\nRecorrido en PostOrden:");
        arbol.postOrden(arbol.raiz);
    }
}
