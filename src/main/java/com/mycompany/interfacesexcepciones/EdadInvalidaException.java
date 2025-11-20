package com.mycompany.interfacesexcepciones;

/**
 * Excepción personalizada para edades inválidas
 */
public class EdadInvalidaException extends Exception {
    
    public EdadInvalidaException(String mensaje) {
        super(mensaje);
    }
    
    public EdadInvalidaException(int edad) {
        super("La edad " + edad + " es inválida. Debe estar entre 0 y 120 años.");
    }
}

