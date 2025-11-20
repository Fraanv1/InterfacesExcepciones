package com.mycompany.interfacesexcepciones;

import java.util.Scanner;

/**
 * Clase principal que demuestra el uso de interfaces y manejo de excepciones
 * 
 * @author Frappo
 */
public class InterfacesExcepciones {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("==========================================");
        System.out.println("  SISTEMA DE E-COMMERCE Y EXCEPCIONES");
        System.out.println("==========================================");
        
        // PARTE 1: DEMOSTRACIÓN DEL SISTEMA E-COMMERCE
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PARTE 1: SISTEMA DE E-COMMERCE");
        System.out.println("=".repeat(50));
        
        demostrarECommerce();
        
        // PARTE 2: DEMOSTRACIÓN DE EXCEPCIONES
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PARTE 2: EJERCICIOS DE EXCEPCIONES");
        System.out.println("=".repeat(50));
        
        EjerciciosExcepciones ejercicios = new EjerciciosExcepciones();
        
        System.out.println("\nSeleccione un ejercicio (1-5) o 0 para ejecutar todos:");
        System.out.println("1. División segura");
        System.out.println("2. Conversión de cadena a número");
        System.out.println("3. Lectura de archivo");
        System.out.println("4. Validación de edad (excepción personalizada)");
        System.out.println("5. Lectura con try-with-resources");
        System.out.print("Opción: ");
        
        int opcion = scanner.nextInt();
        
        if (opcion == 0) {
            // Ejecutar todos los ejercicios
            ejercicios.divisionSegura();
            ejercicios.conversionCadenaANumero();
            ejercicios.validarEdad();
            // Nota: Los ejercicios de archivo requieren archivos existentes
            System.out.println("\nNota: Los ejercicios 3 y 5 requieren archivos existentes.");
            System.out.println("Puede ejecutarlos individualmente si tiene archivos de prueba.");
        } else {
            switch (opcion) {
                case 1:
                    ejercicios.divisionSegura();
                    break;
                case 2:
                    ejercicios.conversionCadenaANumero();
                    break;
                case 3:
                    ejercicios.lecturaArchivo();
                    break;
                case 4:
                    ejercicios.validarEdad();
                    break;
                case 5:
                    ejercicios.lecturaConTryWithResources();
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
        
        ejercicios.cerrar();
        scanner.close();
    }
    
    /**
     * Demuestra el funcionamiento del sistema de e-commerce
     */
    private static void demostrarECommerce() {
        System.out.println("\n--- Creando productos ---");
        Producto producto1 = new Producto("Laptop", 1200.00);
        Producto producto2 = new Producto("Mouse", 25.50);
        Producto producto3 = new Producto("Teclado", 75.00);
        
        System.out.println(producto1);
        System.out.println(producto2);
        System.out.println(producto3);
        System.out.println("Total producto1: $" + producto1.calcularTotal());
        
        System.out.println("\n--- Creando cliente ---");
        Cliente cliente = new Cliente("Juan Pérez", "juan@example.com");
        System.out.println(cliente);
        
        System.out.println("\n--- Creando pedido ---");
        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(producto1);
        pedido.agregarProducto(producto2);
        pedido.agregarProducto(producto3);
        
        System.out.println(pedido);
        System.out.println("Total del pedido: $" + pedido.calcularTotal());
        
        System.out.println("\n--- Cambiando estado del pedido (notificación) ---");
        pedido.cambiarEstado("EN_PROCESO");
        pedido.cambiarEstado("ENVIADO");
        pedido.cambiarEstado("ENTREGADO");
        
        System.out.println("\n--- Procesando pagos ---");
        TarjetaCredito tarjeta = new TarjetaCredito("1234-5678-9012-3456", "Juan Pérez");
        tarjeta.procesarPago(pedido.calcularTotal());
        
        System.out.println("\n--- Procesando pago con PayPal (con descuento) ---");
        PayPal paypal = new PayPal("juan@example.com", 0.15); // 15% de descuento
        double totalConDescuento = paypal.aplicarDescuento(pedido.calcularTotal());
        System.out.println("Total original: $" + pedido.calcularTotal());
        System.out.println("Total con descuento (15%): $" + totalConDescuento);
        paypal.procesarPago(pedido.calcularTotal());
        
        System.out.println("\n--- Demostración de polimorfismo ---");
        Pagable[] elementos = {producto1, producto2, pedido};
        System.out.println("\nCalculando totales usando la interfaz Pagable:");
        double sumaTotal = 0;
        for (Pagable elemento : elementos) {
            double total = elemento.calcularTotal();
            System.out.println("Total: $" + total);
            sumaTotal += total;
        }
        System.out.println("Suma total: $" + sumaTotal);
    }
}
