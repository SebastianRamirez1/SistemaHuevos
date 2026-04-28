/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import domain.Venta;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SEBASTIAN
 */
public class Hoja {
    private List<Venta> ventas = new ArrayList<>(); 
    
    public void agregarVenta(Venta venta){
        ventas.add(venta);
    }
    
    public int totalHuevos(){
        double total_venta = 0;
        for (Venta venta_renglon : ventas) {
            total_venta = venta_renglon.getCantidad();
        }
        return (int) total_venta;
    }
    
    public double totalDinero(){
        double total_venta = 0;
        for (Venta venta_renglon : ventas) {
            total_venta = venta_renglon.getTotalDinero();
        }
        return total_venta;
    }

    public List<Venta> getVentas() {
        return ventas;
    }
    
    
    
}
