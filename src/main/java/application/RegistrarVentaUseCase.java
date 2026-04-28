/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package application;

import domain.*;

/**
 *
 * @author SEBASTIAN
 */
public class RegistrarVentaUseCase {
    private Hoja hoja;
    
    public RegistrarVentaUseCase(Hoja hoja){
        this.hoja = hoja;
    }
    
    
    public void ejecutar(String nombre, int cantidad, double pago, double abono, double transferencia){
        Producto p = new Producto(nombre);
        Venta v = new Venta(p, cantidad, pago,abono, transferencia);
        hoja.agregarVenta(v);
    }
    
}
