package ESTUDIANTE;

public class ESTUDIANTE {
    
    // Atributos
    private String nombre;
    private double calificaciones;
    
    // Constructor
    public ESTUDIANTE( String nombre, double calificaciones) {
        
        this.nombre = nombre;
        this.calificaciones = calificaciones;
        
    }
    
    // Métodos get
    public String getNombre() { return nombre; }
    public double getCalificaciones() { return calificaciones; }
    
    // Métodos set
    public void setNombre( String nombre ) { this.nombre = nombre; }
    public void setCalificaciones ( double calificaciones) { this.calificaciones = calificaciones; }
    
    
    
}
