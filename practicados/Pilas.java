
package practicados;

/**
 *
 * @author Nat
 */
public class Pilas <T> implements PilaADT<T>{
    private T[] pila;
    private int tope;
    private final int MAX=100;

    public Pilas() {
        pila = (T[])new Object[MAX];
        tope = -1;
    }
    
    @Override
    public void push(T dato) {
        if(tope + 1 == pila.length)
            expande();
        tope++;
        pila[tope] = dato;
    }
    
    private void expande(){
        T[] masGrande = (T[]) new Object[pila.length * 2];
        for(int i = 0; i <= tope; i++)
            masGrande[i] = pila[i];
        pila = masGrande;
    }

    @Override
    public boolean isEmpty() {
        return tope == -1; // Vacia cuando el tope es -1.
        }

    @Override
    public T peek() {
        if(!isEmpty())
            return pila[tope];
        throw new ExcepcionColeccionVacia("La pila no tiene elementos");
    }
    
    public String toString(){
        StringBuilder sB = new StringBuilder();
        
        for(int i = 0; i <= tope ; i++)
            sB.append(pila[i]).append(" ");
        return sB.toString();
    }
    
}
