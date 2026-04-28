/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import domain.Stock;
import domain.Dia;
import domain.Hoja;

/**
 *
 * @author SEBASTIAN
 */
public class SistemaVentas {
    private Dia dia = new Dia();
    private Hoja hojaActual = new Hoja();
    private Stock stock;
    
    
    public SistemaVentas(int stockInicial){
        this.stock = new Stock(stockInicial);
    }
}
