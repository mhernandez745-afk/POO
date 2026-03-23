package LABORATORIO;

public class Cliente {
    
    // Atributos
    private String nombre;
    private String correo;
    private String telefono;
    
    // Constructor
    public Cliente( String nombre, String correo, String telefono) {
        
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        
    }
    
    // Métodos get
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
    
    // Métodos set
    public void setNombre() { this.nombre = nombre; }
    public void setCorreo() { this.correo = correo; }
    public void setTelefono() { this.telefono = telefono; }
    
    // Mostrar info
    public void mostrarInfo() {
        
        System.out.println           (      "Nombre: " + nombre + "\n" +
                                            "Correo: " + correo + "\n" + 
                                            "Télefono: " + telefono + "\n");
    }
    
    
    
    
    
}
