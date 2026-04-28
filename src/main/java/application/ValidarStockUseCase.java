/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package application;

import domain.Dia;
import domain.Stock;

/**
 *
 * @author SEBASTIAN
 */
public class ValidarStockUseCase {

    private Stock stock;
    private Dia dia;

    public ValidarStockUseCase(Stock stock, Dia dia) {
        this.stock = stock;
        this.dia = dia;
    }
    
    public boolean ejecutar(int stockFisico){
        int vendidos = dia.totalHuevos();
        return stock.cuadra(vendidos, stockFisico);
    }

    
    
}
