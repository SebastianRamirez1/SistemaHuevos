/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author SEBASTIAN
 */
public class Stock {
    private int inicial;
    
    public Stock(int incial){
        this.inicial = inicial;
    }
    
    public int calcularFinal(int vendidos){
        return inicial - vendidos;
    }
    
    public boolean cuadra(int vendidos, int fisico){
        return calcularFinal(vendidos) == fisico;
    }
}
