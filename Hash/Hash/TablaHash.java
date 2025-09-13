
package Hash;

import java.util.Hashtable;

/**
 *
 * @author HP
 */
public class TablaHash {
    private Hashtable<String, PacienteLab> tablaHash;
    private Hashtable<String, Integer> tablaHashCodes;

    // Constructor
    public TablaHash() {
        tablaHash=new Hashtable<>();
        tablaHashCodes=new Hashtable<>();
    }
    
    public void agregarPaciente(int numP, String numeros) {
        PacienteLab paciente=new PacienteLab(numP, numeros);
        String id = paciente.getId();  // Usamos el ID del paciente como clave hash
        tablaHash.put(id, paciente);
        tablaHashCodes.put(numeros, tablaHashCodes.getOrDefault(numeros, 0) + 1);
    }
    
    public int cuentaPacientesSimilares(String numeros) {
        // Usamos la secuencia de números como clave
        return tablaHashCodes.getOrDefault(numeros, 0);        
    }
    

}
