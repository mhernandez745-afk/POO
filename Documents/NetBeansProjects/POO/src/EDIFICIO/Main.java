package EDIFICIO;

import javax.swing.JOptionPane;
import java.util.Random;

public class Main {
    
    // Método 1. Z / Y    (1)
    public static Double ZY ( double a, int i) {
        
        double zy = a / i;
        
        return zy;
    }
                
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
        
        // (1)                                                       ZY1 = zy
        double ZY1 = ZY( teclado.area, teclado.inquilinos);
        
        JOptionPane.showMessageDialog(null,"El edificio 1 (Teclado) tiene: " + teclado.pisos +
                                        " donde viven "+ teclado.inquilinos +" inquilinos "+
                                        " en un área de " + teclado.area + " metros cuadrados, el área por persona es "+ ZY1 +
                                        " metros por persona.");
        
        // Datos aleatorios
        
        // Se crea el objeto random
        Random rand = new Random();
        
        int p2 = rand.nextInt();
        double a2 = rand.nextDouble();
        int i2 = rand.nextInt();
        
        // Crea el objeto tipo Edifificio
        Edificio aleatorio = new Edificio(p2, a2, i2);
        
        // ZY2 = zy
        double ZY2 = ZY( aleatorio.area, aleatorio.inquilinos);
        
        
        JOptionPane.showMessageDialog(null,"El edificio 2 (Aleatorios) tiene: " + aleatorio.pisos +
                                        " donde viven "+ aleatorio.inquilinos +" inquilinos "+
                                        " en un área de " + aleatorio.area + " metros cuadrados, el área por persona es "+ ZY2 +
                                        " metros por persona.");
        
        // Código fuente 
        Edificio fuente = new Edificio(10, 50, 30);
        
        // ZY3 = zy
        double ZY3 = ZY( fuente.area, fuente.inquilinos);
        
        JOptionPane.showMessageDialog(null,"El edificio 2 (Fuente) tiene: " + fuente.pisos +
                                        " donde viven "+ fuente.inquilinos +" inquilinos "+
                                        " en un área de " + fuente.area + " metros cuadrados, el área por persona es "+ ZY3 +
                                        " metros por persona.");
        
        
    }
    
}
