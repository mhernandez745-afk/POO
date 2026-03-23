
package PERSONA;

import javax.swing.JOptionPane;

public class Main {
    
    // Método 1. Crea el objeto
    public static Persona Objeto() {
        
            String nombre = JOptionPane.showInputDialog("Dígite el nombre: ");
            String edad = JOptionPane.showInputDialog("Dígite la edad: ");
            String cedula = JOptionPane.showInputDialog("Dígite la cédula: ");
            String sexo = JOptionPane.showInputDialog("Dígite el sexo: ");
            String peso = JOptionPane.showInputDialog("Dígite el peso: " );
            String altura = JOptionPane.showInputDialog("Dígite la altura: ");
            
            // String ->
            int e = Integer.parseInt(edad);
            int c = Integer.parseInt(cedula);
            double p = Double.parseDouble(peso);
            double a = Double.parseDouble(altura);
            
            // Se crea el objeto
            Persona objeto = new Persona(nombre, e, c, sexo, p, a);
            
            // Y lo devuelve
            return objeto;
        
    }
    
    // Método 2. Muestra msj de su peso                r = respuesta
    public static String PesoIdeal( int r ) {
        
        String texto = "";
        
        switch (r) {
            
            case -1: texto = "Esta debajo del peso.";break;
            
            case 0: texto = "Esta en el peso ideal. "; break;
            
            case 1: texto = "Esta con sobrepreso. "; break;
            
        }
        
        return texto;
        
    }
    
    public static void main(String[] args) {
        
        // Se crean los tres objetos, utilizando el método 1
        Persona obj1 = Objeto();
        JOptionPane.showMessageDialog(null, "Persona 1: \n" + obj1.toString() );
        
        Persona obj2 = Objeto();
        JOptionPane.showMessageDialog(null, "Persona 2: \n" + obj2.toString() );
        
        Persona obj3 = Objeto();
        JOptionPane.showMessageDialog(null, "Persona 3: \n" + obj3.toString() );
        
        // Comprobar que esté en su peso ideal                 obj1. método de la clase
        int respuesta1 = obj1.IMC( obj1.getPeso() , obj1.getAltura() );
        int respuesta2 = obj2.IMC ( obj2.getPeso() , obj2.getAltura() );
        int respuesta3 = obj3.IMC ( obj3.getPeso(), obj3.getAltura() );
          
        // Guarda el mensaje, utilizando el método 2
        String msj1 = PesoIdeal( respuesta1 );
        String msj2 = PesoIdeal ( respuesta2 );
        String msj3 = PesoIdeal ( respuesta3) ;
        
        // Guarda el mensaje, utilizando el método de la clase Persona
        String m1 = obj1.MayorEdad( obj1.getEdad() );
        String m2 = obj2.MayorEdad( obj2.getEdad() );
        String m3 = obj3.MayorEdad( obj3.getEdad() );
        
        // Muestra un mensaje de los 3 objetos
        JOptionPane.showMessageDialog(null, "Persona 1: " + msj1 +"\n"+ m1+ "\n" 
                                      + "Persona 2: " + msj2 + "\n" + m2+ "\n" 
                                      +"Persona 3: "+ msj3 + "\n" + m3);
        
        
    }
}
