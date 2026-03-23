package EDIFICIO_PRIVADO;

// Cuando todo es público, no es tan necesario get y set

// Pero cuando los atributos son privados, ahí es MUY importante get y set

// Ya que lo privado, no sale de la clase, y la única forma de conocer esos atributos privados es utilizando los métodos get y set

// Y los métodos lo que hacen es retornar esa variable privada.

public class Edificio {
    
    // Atributos privados
    private int pisos;
    private double area;
    private int inquilinos;
    
    // Constructor                              Asigna valores a los atributos a partir de los argumentos
    public Edificio( int pisos, double area, int inquilinos) {
        
        this.pisos = pisos;
        this.area = area;
        this.inquilinos = inquilinos;
        
    }
    
    // Métodos 
    
    public int getPisos() {
        return pisos;
    }
    
    public double getArea() {
        return area;
    }
    
    public int getInquilinos() {
        return inquilinos;
    }
    
    // Método que calcula el área por inquilino
    public double ZY() {
        return area / inquilinos;
    }
    
    // Método toString para mostrar información
    public String toString() {
        
        return "Pisos: " + pisos + "\n" + "Área: " + area + "\n" +"Inquilinos: " + inquilinos + "\n" + "Área por persona: " + ZY() ;
    }
    
}


