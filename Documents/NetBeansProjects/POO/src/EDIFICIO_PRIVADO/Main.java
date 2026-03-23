
package EDIFICIO_PRIVADO;

import javax.swing.JOptionPane;
import java.util.Random;

public class Main {
    
    public static void main(String[] args) {
        
        String pisos = JOptionPane.showInputDialog("Dígite el número de pisos: ");
        String area = JOptionPane.showInputDialog("Dígite el área del edificio: ");
        String inquilinos = JOptionPane.showInputDialog("Dígite el número de inquilinos: ");
        
        // Convierte de string
        int p = Integer.parseInt(pisos);
        double a = Double.parseDouble(area);
        int i = Integer.parseInt(inquilinos);
       
        // Crea el objeto de tipo edificio
        Edificio teclado = new Edificio(p,a,i);
        
        // Como ya se creó el objeto, se puede acceder a sus métodos     
        JOptionPane.showMessageDialog(null, teclado.toString() );
        
        // Aleatorios
        Random rand = new Random();
        
        Edificio aleatorios = new Edificio( rand.nextInt(10), rand.nextInt(10), rand.nextInt(10) );
        
        JOptionPane.showMessageDialog(null, aleatorios.toString() );
        
        // Código fuente
        Edificio fuente = new Edificio(10, 20, 30);
        
        JOptionPane.showMessageDialog(null, fuente.toString() );
        
    }
    
}
