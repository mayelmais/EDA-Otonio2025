
package practicados;

/**
 *
 * @author Nat
 */
public class NodoDoble <T> {
    private T dato;
    private NodoDoble<T> izquierdo;
    private NodoDoble<T> derecho;

    public NodoDoble() {
        izquierdo = null;
        derecho = null;
    }

    public NodoDoble(T dato) {
        this.dato = dato;
    }

    public NodoDoble(T dato, NodoDoble<T> anterior, NodoDoble<T> siguiente) {
        this.dato = dato;
        this.izquierdo = anterior;
        this.derecho = siguiente;
    }

    public NodoDoble(NodoDoble<T> siguiente) {
        this.derecho = siguiente;
    }
    
    public T getDato() {
        return dato;
    }

    public NodoDoble<T> getIzquierdo() {
        return izquierdo;
    }

    public NodoDoble<T> getDerecho() {
        return derecho;
    }

    public void setIzquierdo(NodoDoble<T> anterior) {
        this.izquierdo = anterior;
    }

    public void setDerecho(NodoDoble<T> siguiente) {
        this.derecho = siguiente;
    }
    
    
}

