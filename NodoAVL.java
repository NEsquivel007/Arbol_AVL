

public class NodoAVL {

    // Atributos.
    private int llave;
    private NodoAVL hijoIzquierdo;
    private NodoAVL hijoDerecho;
    private int altura;

    // Constructor.
    public NodoAVL(int llave) {
        this.llave = llave;
        this.hijoIzquierdo = null;
        this.hijoDerecho = null;
        this.altura = 1; // Una hoja tiene altura 1.
    }

    // Getters.
    public int getLlave() {
        return llave;
    }

    public NodoAVL getHijoIzquierdo() {
        return hijoIzquierdo;
    }

    public NodoAVL getHijoDerecho() {
        return hijoDerecho;
    }

    public int getAltura() {
        return altura;
    }

    // Setters.
    public void setLlave(int llave) {
        this.llave = llave;
    }

    public void setHijoIzquierdo(NodoAVL hijoIzquierdo) {
        this.hijoIzquierdo = hijoIzquierdo;
    }

    public void setHijoDerecho(NodoAVL hijoDerecho) {
        this.hijoDerecho = hijoDerecho;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public int evaluarAltura(NodoAVL nodoEvaluar) {
        if (nodoEvaluar == null) {
            return 0;
        }
        return nodoEvaluar.getAltura();
    }

    public int evaluarBalance(NodoAVL nodoEvaluar) {
        if (nodoEvaluar == null) {
            return 0;
        }
        return evaluarAltura(nodoEvaluar.getHijoIzquierdo())
                - evaluarAltura(nodoEvaluar.getHijoDerecho());
    }

    public int balancear() {
        return evaluarBalance(this);
    }

    // Rotación simple a la izquierda.
    public NodoAVL rotarIzquierda(NodoAVL nodoRotar) {
        NodoAVL nuevoPadre = nodoRotar.getHijoDerecho();
        NodoAVL nodoTemp = nuevoPadre.getHijoIzquierdo();

        // Rotación izquierda.
        nuevoPadre.setHijoIzquierdo(nodoRotar);
        nodoRotar.setHijoDerecho(nodoTemp);

        // Actualizar alturas.
        nodoRotar.actualizarAltura();
        nuevoPadre.actualizarAltura();

        return nuevoPadre;
    }

    // Rotación simple a la derecha.
    public NodoAVL rotarDerecha(NodoAVL nodoRotar) {
        NodoAVL nuevoPadre = nodoRotar.getHijoIzquierdo();
        NodoAVL temp = nuevoPadre.getHijoDerecho();

        // Rotación derecha.
        nuevoPadre.setHijoDerecho(nodoRotar);
        nodoRotar.setHijoIzquierdo(temp);

        // Actualizar alturas.
        nodoRotar.actualizarAltura();
        nuevoPadre.actualizarAltura();

        return nuevoPadre;
    }

    // Rotación doble izquierda-derecha (LR).
    public NodoAVL rotarIzquierdaDerecha(NodoAVL nodoRotar) {
        nodoRotar.setHijoIzquierdo(rotarIzquierda(nodoRotar.getHijoIzquierdo()));
        return rotarDerecha(nodoRotar);
    }

    // Rotación doble derecha-izquierda (RL).
    public NodoAVL rotarDerechaIzquierda(NodoAVL nodoRotar) {
        nodoRotar.setHijoDerecho(rotarDerecha(nodoRotar.getHijoDerecho()));
        return rotarIzquierda(nodoRotar);
    }

    public void actualizarAltura() {
        this.altura = Math.max(
                evaluarAltura(hijoIzquierdo),
                evaluarAltura(hijoDerecho)
        ) + 1;
    }
}
