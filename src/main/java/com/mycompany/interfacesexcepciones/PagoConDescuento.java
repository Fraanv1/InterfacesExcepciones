package com.mycompany.interfacesexcepciones;

/**
 * Interfaz para pagos que pueden aplicar descuentos
 */
public interface PagoConDescuento extends Pago {
    double aplicarDescuento(double monto);
}

