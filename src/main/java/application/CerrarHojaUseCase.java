/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package application;

import domain.Dia;
import domain.Hoja;

/**
 *
 * @author SEBASTIAN
 */
public class CerrarHojaUseCase {
    private Dia dia;
    
    public CerrarHojaUseCase(Dia dia){
        this.dia = dia;
    }
    
    public void ejecutar(Hoja hoja){
        dia.agregarHoja(hoja);
    }
}
