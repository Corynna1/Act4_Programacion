/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package producto;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        // Crear lista de productos
        ArrayList<Producto> inventario = new ArrayList<>();

        // Instanciar diferentes tipos de productos
        inventario.add(new Electronico("Laptop", 1200.50, 5, 24));
        inventario.add(new Alimento("Leche", 1.20, 50, "2026-04-01"));
        inventario.add(new Ropa("Camiseta", 15.00, 20, "M"));

        // Mostrar información de todos los productos usando polimorfismo
        for (Producto p : inventario) {
            p.mostrarInformacion(); 
            System.out.println("---------------------------");
        }
    }
}