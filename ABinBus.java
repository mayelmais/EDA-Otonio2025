
package practicados;

/**
 *
 * @author Nat
 */
public class ABinBus <T extends Comparable <T>> {
    private NodoDoble<T> raiz;

    public ABinBus() {
        raiz = null;
    }
    
    public boolean estaVacio(){
        return raiz == null;
    }
    
    public String preOrden(){
        StringBuilder sb = new StringBuilder();
        preOrden(raiz, sb);
        return sb.toString();
    }

    private void preOrden(NodoDoble<T> actual, StringBuilder sb) {
        if(actual != null){
            sb.append(actual.getDato()).append(" ");
            preOrden(actual.getIzquierdo(), sb);
            preOrden(actual.getDerecho(), sb);
        }
    }
    
    public String inOrden(){
        StringBuilder sb = new StringBuilder();
        inOrden(raiz, sb);
        return sb.toString();
    }

    private void inOrden(NodoDoble<T> actual, StringBuilder sb) {
        if(actual != null){
            inOrden(actual.getIzquierdo(), sb);
            sb.append(actual.getDato()).append(" ");
            inOrden(actual.getDerecho(), sb);
        }
    }
    
    public String postOrden(){
        StringBuilder sb = new StringBuilder();
        postOrden(raiz, sb);
        return sb.toString();
    }

    private void postOrden(NodoDoble<T> actual, StringBuilder sb) {
        if(actual != null){
            postOrden(actual.getIzquierdo(), sb);
            postOrden(actual.getDerecho(), sb);
            sb.append(actual.getDato()).append(" ");
        }
    }    
    
    /*public boolean agrega(T dato){
        boolean resp = false;
        if(estaVacio()){
            raiz = new NodoDoble(dato);
            resp = true;
        }
        else {
            if(raiz.getDato().compareTo(dato) > 0)
                resp =  agrega(raiz.getIzquierdo(), dato);
            else
                if(raiz.getDato().compareTo(dato) < 0)
                    resp = agrega(raiz.getDerecho(), dato);
        }
        return resp;
    }*/
    
    public boolean agrega(T dato){
        boolean resp = false;
        if(estaVacio()){
            raiz = new NodoDoble(dato);
            resp = true;
        }
        else 
            resp = agrega(raiz, dato);
        return resp;
    }

    private boolean agrega(NodoDoble<T> actual, T dato) {
        if(actual.getDato().equals(dato))
            return false;
        else {
            if(actual.getDato().compareTo(dato) > 0){
                if(actual.getIzquierdo() == null){
                    actual.setIzquierdo(new NodoDoble(dato));
                    return true;
                }
                else
                    return agrega(actual.getIzquierdo(), dato);
            }
            else {
                if(actual.getDerecho() == null){
                    actual.setDerecho(new NodoDoble(dato));
                    return true;
                }
                else {
                    return agrega(actual.getDerecho(), dato);
                }
            }  
        }
    }
    
    
}
