/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import domain.Hoja;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SEBASTIAN
 */
public class Dia {
    private List<Hoja> hojas = new ArrayList<>();
    
    public void agregarHoja(Hoja hoja){
        hojas.add(hoja);
    }
    
    public int totalHuevos(){
        int total_venta = 0;
        for (Hoja venta_hoja : hojas) {
            total_venta = venta_hoja.totalHuevos();
        }
        return total_venta;
    }
    
    public double totalDinero(){
        double total_venta = 0;
        for (Hoja venta_hoja : hojas) {
            total_venta = venta_hoja.totalDinero();
        }
        return total_venta;
    }
    
}
