
package practicados;

/**
 *
 * @author Nat
 */
public class ExcepcionColeccionVacia extends RuntimeException{

    public ExcepcionColeccionVacia() {
    }
    
    public ExcepcionColeccionVacia(String mensaje) {
        super(mensaje);
    }
}
