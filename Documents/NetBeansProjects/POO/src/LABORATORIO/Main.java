package LABORATORIO;

public class Main {
    
    public static void main( String[] args) {
        
        // El objeto cliente ya está creado en Factura
               
        // Productos
        Producto obj1 = new Producto("Gafas", 500, "2221081", 1);
        Producto obj2 = new Producto("Medias", 10, "00186108", 2);
        
        // Productos con descuento
        ProductoDescuento obj3 = new ProductoDescuento("Pijama", 40, "S3949595", 3, 0.1);
        ProductoDescuento obj4 = new ProductoDescuento ("Moña", 5, "U4586849", 4, 0.02);
        
        // Productos (Se deben ejecutar el método de factura para añadir los objetos)
        
        // Objeto de tipo Factura
        Factura f = new Factura();
        
        // Se ejecuta el método, ingresando como argumentos los productos (objetos)
        f.agregarProducto(obj1);
        f.agregarProducto(obj2);
        f.agregarProducto(obj3);
        f.agregarProducto(obj4);
        
        // Mostrar la factura 
        f.mostrarFactura();
         
        
    }
    
}
