package personas;

public class Personas {

     String genero;
    boolean color;
    String accesorios;
    boolean gafas;
    String prendas;

    // Constructor 
    public Personas(String genero, String c, String accesorios, String gafasTexto, String prendas) {
        this.genero = genero;
        this.color = convertirColor( c );
        this.accesorios = accesorios;
        this.gafas = convertirGafas( gafasTexto );
        this.prendas = prendas;
    }

    // Método que convierten el texto a booleano 
    private boolean convertirColor(String texto) {
        // Devuelve true si el texto es "vivo"
        if (texto.equalsIgnoreCase("si")) {
            return true;
        } else {
            return false;
        }
    }

    private boolean convertirGafas(String texto) {
        // Devuelve true si el texto es "sí"
        if (texto.equalsIgnoreCase("si")) {
            return true;
        } else {
            return false;
        }
    }

    // Método para mostrar texto legible
    private String mostrarColor() {
        if (color) {
            return "si";
        } else {
            return "no";
        }
    }

    private String mostrarGafas() {
        if (gafas) {
            return "si";
        } else {
            return "no";
        }
    }

    // Mostrar toda la información
    public void mostrarInfo() {
        System.out.println("Genero: " + genero);
        System.out.println("Color: " + mostrarColor() );
        System.out.println("Accesorios: " + accesorios);
        System.out.println("Usa gafas: " + mostrarGafas() );
        System.out.println("Prendas: " + prendas + "\n");
       
    }

    // Método principal
    public static void main(String[] args) {
        Personas p1 = new Personas("Femenino", "si", "Aretes", "no", "Vestido");
        Personas p2 = new Personas("Masculino", "no", "Reloj", "si", "Camisa");
        Personas p3 = new Personas("Femenino", "si", "Collar", "si", "Blusa");
        Personas p4 = new Personas("Masculino", "no", "Pulsera", "no", "Pantalon");

        p1.mostrarInfo();
        p2.mostrarInfo();
        p3.mostrarInfo();
        p4.mostrarInfo();
    }
    
}
