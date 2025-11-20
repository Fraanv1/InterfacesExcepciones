package com.mycompany.interfacesexcepciones;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/**
 * Clase con ejercicios sobre manejo de excepciones
 */
public class EjerciciosExcepciones {
    private Scanner scanner;
    
    public EjerciciosExcepciones() {
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Ejercicio 1: División segura
     * Maneja ArithmeticException si el divisor es cero
     */
    public void divisionSegura() {
        System.out.println("\n=== Ejercicio 1: División Segura ===");
        try {
            System.out.print("Ingrese el dividendo: ");
            double dividendo = scanner.nextDouble();
            
            System.out.print("Ingrese el divisor: ");
            double divisor = scanner.nextDouble();
            
            if (divisor == 0) {
                throw new ArithmeticException("No se puede dividir por cero");
            }
            
            double resultado = dividendo / divisor;
            System.out.println("Resultado: " + dividendo + " / " + divisor + " = " + resultado);
            
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
    
    /**
     * Ejercicio 2: Conversión de cadena a número
     * Maneja NumberFormatException si la cadena no es un número válido
     */
    public void conversionCadenaANumero() {
        System.out.println("\n=== Ejercicio 2: Conversión de Cadena a Número ===");
        try {
            System.out.print("Ingrese un número entero: ");
            String texto = scanner.next();
            
            int numero = Integer.parseInt(texto);
            System.out.println("Número convertido exitosamente: " + numero);
            
        } catch (NumberFormatException e) {
            System.out.println("Error: El texto ingresado no es un número entero válido.");
            System.out.println("Detalle: " + e.getMessage());
        }
    }
    
    /**
     * Ejercicio 3: Lectura de archivo
     * Maneja FileNotFoundException si el archivo no existe
     */
    public void lecturaArchivo() {
        System.out.println("\n=== Ejercicio 3: Lectura de Archivo ===");
        System.out.print("Ingrese el nombre del archivo a leer: ");
        String nombreArchivo = scanner.next();
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo));
            String linea;
            System.out.println("Contenido del archivo:");
            System.out.println("---------------------");
            
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }
            
            reader.close();
            System.out.println("---------------------");
            System.out.println("Archivo leído exitosamente.");
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: El archivo '" + nombreArchivo + "' no existe.");
            System.out.println("Detalle: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
    
    /**
     * Ejercicio 4: Excepción personalizada
     * Crea y lanza EdadInvalidaException si la edad es inválida
     */
    public void validarEdad() {
        System.out.println("\n=== Ejercicio 4: Validación de Edad ===");
        try {
            System.out.print("Ingrese una edad: ");
            int edad = scanner.nextInt();
            
            if (edad < 0 || edad > 120) {
                throw new EdadInvalidaException(edad);
            }
            
            System.out.println("Edad válida: " + edad + " años");
            
        } catch (EdadInvalidaException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
    
    /**
     * Ejercicio 5: Uso de try-with-resources
     * Lee un archivo con BufferedReader usando try-with-resources
     */
    public void lecturaConTryWithResources() {
        System.out.println("\n=== Ejercicio 5: Lectura con Try-With-Resources ===");
        System.out.print("Ingrese el nombre del archivo a leer: ");
        String nombreArchivo = scanner.next();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            System.out.println("Contenido del archivo:");
            System.out.println("---------------------");
            
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }
            
            System.out.println("---------------------");
            System.out.println("Archivo leído exitosamente con try-with-resources.");
            // El BufferedReader se cierra automáticamente aquí
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: El archivo '" + nombreArchivo + "' no existe.");
            System.out.println("Detalle: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        // No es necesario cerrar el BufferedReader manualmente
    }
    
    public void cerrar() {
        if (scanner != null) {
            scanner.close();
        }
    }
}

