package com.mycompany.interfacesexcepciones;

/**
 * Implementación de pago con PayPal que incluye descuentos
 */
public class PayPal implements PagoConDescuento {
    private String email;
    private double porcentajeDescuento;
    
    public PayPal(String email, double porcentajeDescuento) {
        this.email = email;
        this.porcentajeDescuento = porcentajeDescuento;
    }
    
    public PayPal(String email) {
        this(email, 0.10); // 10% de descuento por defecto
    }
    
    @Override
    public boolean procesarPago(double monto) {
        double montoConDescuento = aplicarDescuento(monto);
        System.out.println("Procesando pago de $" + montoConDescuento + " (descuento aplicado) con PayPal " + email);
        // Simulación de procesamiento
        return true;
    }
    
    @Override
    public double aplicarDescuento(double monto) {
        return monto * (1 - porcentajeDescuento);
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }
    
    public void setPorcentajeDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }
}

