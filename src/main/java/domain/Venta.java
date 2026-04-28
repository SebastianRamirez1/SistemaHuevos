/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import domain.Producto;

/**
 *
 * @author SEBASTIAN
 */
public class Venta {

    private Producto producto;
    private int cantidad;
    private double pago;
    private double abono;
    private double transferencia;

    public Venta(Producto producto, int cantidad, double pago, double abono, double transferencia) {
        
        if(cantidad <= 0){
            throw new IllegalArgumentException("Cantidad invalida");
        }
        this.producto = producto;
        this.cantidad = cantidad;
        this.pago = pago;
        this.abono = abono;
        this.transferencia = transferencia;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }
    
    public double getTotalDinero(){
        return pago + abono + transferencia;
    }
    
    

}
