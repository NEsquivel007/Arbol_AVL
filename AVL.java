import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class AVL {

    // Atributos.
    private NodoAVL raiz;

    // Constructor.
    public AVL() {
        raiz = null;
    }

    private boolean estaVacio() {
        return raiz == null;
    }

    public NodoAVL buscar(int llaveBuscar) {
        if (estaVacio()) {
            System.out.println("El árbol está vacío.\n");
            return null;
        }
        NodoAVL nodoTemp = raiz;
        while (nodoTemp.getLlave() != llaveBuscar) {
            if (llaveBuscar < nodoTemp.getLlave()) {
                nodoTemp = nodoTemp.getHijoIzquierdo();
            } else {
                nodoTemp = nodoTemp.getHijoDerecho();
            }
            if (nodoTemp == null) {
                System.out.println("El nodo buscado no está en el árbol.\n");
                return null;
            }
        }
        return nodoTemp;
    }

    // Método auxiliar privado para balancear un nodo tras una inserción/eliminación.
    private NodoAVL balancearNodo(NodoAVL nodo) {
        int balance = nodo.balancear();

        // Desbalance izquierdo-izquierdo.
        if (balance > 1 && nodo.getHijoIzquierdo().balancear() >= 0) {
            return nodo.rotarDerecha(nodo);
        }

        // Desbalance izquierdo-derecho.
        if (balance > 1 && nodo.getHijoIzquierdo().balancear() < 0) {
            return nodo.rotarIzquierdaDerecha(nodo);
        }

        // Desbalance derecho-derecho.
        if (balance < -1 && nodo.getHijoDerecho().balancear() <= 0) {
            return nodo.rotarIzquierda(nodo);
        }

        // Desbalance derecho-izquierdo.
        if (balance < -1 && nodo.getHijoDerecho().balancear() > 0) {
            return nodo.rotarDerechaIzquierda(nodo);
        }

        return nodo;
    }

    // Método privado para insertar un nodo.
    private NodoAVL insertarNodo(NodoAVL nodo, int llaveInsertar) {
        if (nodo == null) {
            return new NodoAVL(llaveInsertar);
        }

        if (llaveInsertar < nodo.getLlave()) {
            nodo.setHijoIzquierdo(insertarNodo(nodo.getHijoIzquierdo(), llaveInsertar));
        } else if (llaveInsertar > nodo.getLlave()) {
            nodo.setHijoDerecho(insertarNodo(nodo.getHijoDerecho(), llaveInsertar));
        } else {
            System.out.println("La llave ya existe en el árbol.\n");
            return nodo;
        }

        // Actualizar la altura del nodo.
        nodo.actualizarAltura();

        // Balancear el nodo tras la inserción.
        return balancearNodo(nodo);
    }

    // Método público para insertar un nodo.
    public void insertar(int llaveInsertar) {
        raiz = insertarNodo(raiz, llaveInsertar);
    }

    public void enOrden(NodoAVL raizTemp) {
        if (raizTemp != null) {
            enOrden(raizTemp.getHijoIzquierdo());
            System.out.print(raizTemp.getLlave() + " ");
            enOrden(raizTemp.getHijoDerecho());
        }
    }

    public void preOrden(NodoAVL raizTemp) {
        if (raizTemp != null) {
            System.out.print(raizTemp.getLlave() + " ");
            preOrden(raizTemp.getHijoIzquierdo());
            preOrden(raizTemp.getHijoDerecho());
        }
    }

    public void postOrden(NodoAVL raizTemp) {
        if (raizTemp != null) {
            postOrden(raizTemp.getHijoIzquierdo());
            postOrden(raizTemp.getHijoDerecho());
            System.out.print(raizTemp.getLlave() + " ");
        }
    }

    // Wrapper para imprimir en orden desde afuera.
    public void imprimirEnOrden() {
        enOrden(raiz);
        System.out.println();
    }

    // Método privado para eliminar un nodo.
    private NodoAVL eliminarNodo(NodoAVL nodo, int llaveEliminar) {
        if (nodo == null) {
            System.out.println("La llave no está en el árbol.\n");
            return null;
        }

        if (llaveEliminar < nodo.getLlave()) {
            nodo.setHijoIzquierdo(eliminarNodo(nodo.getHijoIzquierdo(), llaveEliminar));
        } else if (llaveEliminar > nodo.getLlave()) {
            nodo.setHijoDerecho(eliminarNodo(nodo.getHijoDerecho(), llaveEliminar));
        } else {
            // Nodo encontrado.
            if (nodo.getHijoIzquierdo() == null || nodo.getHijoDerecho() == null) {
                NodoAVL hijo = (nodo.getHijoIzquierdo() != null)
                        ? nodo.getHijoIzquierdo()
                        : nodo.getHijoDerecho();

                if (hijo == null) {
                    nodo = null;
                } else {
                    nodo = hijo;
                }
            } else {
                // 2 hijos: buscar sucesor en subárbol derecho.
                NodoAVL sucesor = nodo.getHijoDerecho();
                while (sucesor.getHijoIzquierdo() != null) {
                    sucesor = sucesor.getHijoIzquierdo();
                }
                nodo.setLlave(sucesor.getLlave());
                nodo.setHijoDerecho(eliminarNodo(nodo.getHijoDerecho(), sucesor.getLlave()));
            }
        }

        if (nodo == null) {
            return null;
        }

        // Actualizar altura del nodo después de eliminar.
        nodo.actualizarAltura();

        // Balancear nodo después de una eliminación.
        return balancearNodo(nodo);
    }

    // Método público para eliminar un nodo.
    public void eliminar(int llaveEliminar) {
        raiz = eliminarNodo(raiz, llaveEliminar);
    }

    // Imprimir árbol en la consola en forma de pirámide.
    public void imprimirArbolPiramide() {
        if (raiz == null) {
            System.out.println("El árbol está vacío.\n");
            return;
        }

        int altura = raiz.getAltura();

        Queue<NodoAVL> colaNodos = new LinkedList<>();
        colaNodos.add(raiz);

        for (int nivel = 1; nivel <= altura; nivel++) {
            int nodosNivel = (int) Math.pow(2, nivel - 1);

            int espacioInicial = (int) Math.pow(2, altura - nivel) - 1;
            int espacio = (int) Math.pow(2, altura - nivel + 1) - 1;

            for (int i = 0; i < espacioInicial; i++) {
                System.out.print("   ");
            }

            List<NodoAVL> siguientes = new ArrayList<>();
            for (int i = 0; i < nodosNivel; i++) {
                NodoAVL nodo = colaNodos.poll();
                if (nodo != null) {
                    System.out.printf("%3d", nodo.getLlave());
                    siguientes.add(nodo.getHijoIzquierdo());
                    siguientes.add(nodo.getHijoDerecho());
                } else {
                    System.out.print("   ");
                    siguientes.add(null);
                    siguientes.add(null);
                }

                for (int j = 0; j < espacio; j++) {
                    System.out.print("   ");
                }
            }
            System.out.println();

            colaNodos.addAll(siguientes);
        }
    }
}
