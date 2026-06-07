/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author m27ly
 */
package tarea6ed;

public class Tarea6EDClase {
    public void aplicarDescuento(double precioProducto, int numProductos){     
        double total;
        if(numProductos > LIMITE_PRODUCTOS)
            precioProducto -= DESCUENTO_CANTIDAD;
        if (numProductos != 0){
            total = precioProducto * 0.8;
            mostrarResultado(total);
        } else {
            total = precioProducto * 0.95;
            mostrarResultado(total);
        }   
    }

    private void mostrarResultado(double total) {
        System.out.println("El total a pagar es:" + total);
        System.out.println("Enviado");
    }
    private static final int DESCUENTO_CANTIDAD = 5;
    private static final int LIMITE_PRODUCTOS = 3;
}