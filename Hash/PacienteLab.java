package Hash;

import java.util.Objects;
import java.util.Random;

/**
 *
 * @author HP
 */
public class PacienteLab {
    private int numPaciente;
    private String numeros;

    public PacienteLab(int numPaciente, String numeros) {
        this.numPaciente = numPaciente;
        this.numeros=numeros;
    }

    public PacienteLab(String numeros) {
        this.numeros=numeros;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 67 * hash + Objects.hashCode(this.numeros);
        return hash;
    }

    public boolean equals(PacienteLab other) {
        boolean resp=false;
        if(this.numeros.equals(other.numeros))
            resp=true;
        return resp;
    }

    @Override
    public String toString() {
        return "\nPacienteLab:" + "\n numeroPaciente: " + numPaciente + "\n resultadosLab: " + numeros;
    }
    
    public String getId() {
        return String.valueOf(numeros.hashCode());  // Genera un ID único basado en el hashcode
    }
    
        
    
}
