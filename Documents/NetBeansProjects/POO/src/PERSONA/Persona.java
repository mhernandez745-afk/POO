package PERSONA;


public class Persona {
    
    // Atributos
    private String nombre;
    private int edad;
    private int cedula;
    private String sexo;
    private double peso;
    private double altura;
    
    // Constructor
    public Persona( String nombre, int edad, int cedula, String sexo, double peso, double altura) {
        
        this.nombre = nombre;
        this.edad = edad;
        this.cedula = cedula;
        this.sexo = sexo;
        this.peso = peso;
        this.altura = altura;        
    } 
    
    // Métodos get
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }   
    public int getCedula() {return cedula; }   
    public String getSexo() {return sexo; }   
    public double getPeso() {return peso; }
    public double getAltura() {return altura; }
    
    // Métodos set
    
    
    
    
    // Método IMC
    public int IMC( double peso, double altura) {
        
        int rta = 0;
        
        double IMC = peso / ( Math.pow(altura, 2) );
        
        // Peso ideal
        if ( IMC > 18.5 && IMC < 24.9) {
            rta = 0;
        }
        
        // Debajo de peso
        else if ( IMC < 18.5 ) { rta = -1; }
        
        // Sobrepreso
        else if ( IMC > 25) { rta = 1; }
        
        return rta;
        
    }
    
    // Método mayor de edad                      x = edad
    public String MayorEdad( int x) {
        
        String rta2 = "";
        
        if ( x < 18) {  rta2 = "Es menor de edad" ;     }
        
        else { rta2 = "Es mayor de edad"; }
        
        return rta2;
        
    }
    
    // Método para imprimir información del objeto
    public String toString() { 
    
        return "Nombre: " + nombre + "\n" + "Edad: " + edad + "\n" +"Cédula: " + cedula + "\n" +"Sexo: " + sexo +"\n" +"Peso: " + peso +"\n"+ "Altura: " + altura;
    }
        
    
    
    
    
}
