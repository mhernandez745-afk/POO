package LABORATORIO;

// Herencia
public class ProductoDescuento extends Producto {
    
    // Atributo
    private double descuento;
    
    // Constructor
    public ProductoDescuento ( String nombre, double precio, String codigo, int stock, double descuento ) {
        
        super( nombre, precio, codigo, stock);    // Hereda
        
        this.descuento = descuento;        // Viene de aquí
              
    }
    
    // Como el papá es Producto, esta clase hereda los métodos de ella
    
    // Y también los atributos (PERO LOS ATRIBUTOS DE PRODUCTO SON PRIVADOS)
    
    // LOS ATRIBUTOS PRIVADOS NO SON HEREDADOS
    
    // Para eso, utilizamos get y set
    
    // getPrecio - (getPrecio*descuento)
    
    // Y como es heredado, se utiliza super
    
    @Override
    public double getPrecio() { 
        
        double pd = super.getPrecio() - (  super.getPrecio() * descuento);
        
        return pd;}

}
