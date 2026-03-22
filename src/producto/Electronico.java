/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package producto;

import producto.Producto.Garantizable;

public class Electronico extends Producto implements Garantizable {
    private final int garantiaMeses;

    public Electronico(String nombre, double precio, int cantidad, int garantiaMeses) {
        super(nombre, precio, cantidad);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Electrónico: " + getNombre() + ", Precio: " + getPrecio() + ", Cantidad: " + getCantidad());
        mostrarGarantia();
    }

    @Override
    public void mostrarGarantia() {
        System.out.println("Garantía: " + garantiaMeses + " meses");
    }
}