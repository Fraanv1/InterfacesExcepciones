package com.mycompany.interfacesexcepciones;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un pedido con una lista de productos
 */
public class Pedido implements Pagable {
    private List<Producto> productos;
    private String estado;
    private Notificable notificable;
    
    public Pedido() {
        this.productos = new ArrayList<>();
        this.estado = "PENDIENTE";
    }
    
    public Pedido(Notificable notificable) {
        this();
        this.notificable = notificable;
    }
    
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }
    
    @Override
    public double calcularTotal() {
        return productos.stream()
                .mapToDouble(Producto::calcularTotal)
                .sum();
    }
    
    public void cambiarEstado(String nuevoEstado) {
        String estadoAnterior = this.estado;
        this.estado = nuevoEstado;
        
        if (notificable != null) {
            notificable.notificar("El pedido cambió de estado: " + estadoAnterior + " -> " + nuevoEstado);
        }
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public List<Producto> getProductos() {
        return new ArrayList<>(productos);
    }
    
    @Override
    public String toString() {
        return "Pedido{" + "productos=" + productos.size() + ", total=" + calcularTotal() + ", estado=" + estado + '}';
    }
}

