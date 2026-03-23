package LABORATORIO;



public class Factura {
    
    // Objeto de tipo Cliente
    Cliente obj = new Cliente("María","hernandezochoa2004@gmail.com", "3134068062");
    
    // Lista de objetos de tipo Producto
       Producto [] array = new Producto [4];
       
    // Indice            (Ayuda a llenar el array)
       int i = 0;
          
    // Método 1. Agregar productos ( Que son objetos)
    public void agregarProducto( Producto P) {
        
        // Los elementos de la lista, serán los objetos productos
        array[i] = P;
        i += 1;
               
    }
    
    // Método 2. Calcular total (Precio)
    public double calcularTotal() {
        
        // Precio total de todos los productos          
        double total = 0; 
        
        // Se debe acceder a los precios de los productos, que están en un objeto. Y ese objeto, es elemento de un arreglo
        for ( int i=0; i<array.length; i++) {
            
            double p = array[i].getPrecio();
            
            total += p;
            
        }
        
        return total;
             
    }
    
    // Método 3. Mostrar factura
    public void mostrarFactura() {
        
        // Información del cliente
        obj.mostrarInfo();
        
        // Información producto
        for (int i=0; i<array.length; i++) {
            
            array[i].mostrarInfo();
            
        }
        
        // Total
        System.out.println( "Precio total: "  + calcularTotal() + "\n");
        
        
    }
             
        
        
        
        
    
}
