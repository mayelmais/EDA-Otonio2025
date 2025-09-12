
package Hash;

import java.util.ArrayList;

/**
 *
 * @author ICA
 */
public class ArregloLineal {
    ArrayList<PacienteLab> arreglo;

    public ArregloLineal() {
        arreglo=new ArrayList<>();
    }
    
    public void altaPaciente(int numP, String numeros) {
        PacienteLab p1=new PacienteLab(numP, numeros);
        arreglo.add(p1);
    }
    
    public int cuentaIndeticos(String numeros) {
        PacienteLab p1=new PacienteLab(numeros);
        int cont=0;
        for(int i=0; i<arreglo.size(); i++) {
            if(p1.equals(arreglo.get(i)))
                cont++;
        }
        return cont;
    }
    
    public int cuentaPacientes() {
        return arreglo.size();
    }
            
    public String toString() {
        return arreglo.toString();
    }
    
}

