package LABORATORIO;

public class Producto {
    
    // Atributos
    private String nombre;
    private double precio;
    private String codigo;
    private int stock;
    
    // Constructor
    public Producto( String nombre, double precio, String codigo, int stock) {
        
        this.nombre = nombre;
        this.precio = precio;
        this.codigo = codigo;
        this.stock = stock;
        
    }
    
    // Métodos get
    public String getNombre() { return nombre; }    
    public double getPrecio() { return precio; }    
    public String getCodigo() { return codigo; }  
    public int getStock() { return stock; }
    
    // Métodos set
    public void setNombre( String nombre ) { this.nombre = nombre; }
    public void setPrecio (double precio) { this.precio = precio; }
    public void setCodigo( String codigo) { this.codigo = codigo; }
    public void setStock ( int stock) { this.stock = stock; }
    
    // Método imprimir
    public void mostrarInfo() {
        
        System.out.println                  ("Producto: \n" + 
                                            "Nombre: "+ nombre + "\n"+
                                            "Precio: " + precio + "\n"+
                                            "Código: " + codigo + "\n"+
                                            "Stock: " + stock + "\n");
        
    }
    
    
    
}
