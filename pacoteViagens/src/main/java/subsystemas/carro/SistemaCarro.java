/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package subsystemas.carro;

/**
 *
 * @author Anna
 */
public class SistemaCarro {
    
    public double calcularDiaria(TipoCarro tipo) {

        double economico = 150;

        switch (tipo) {

            case EXECUTIVO:
                return economico * 2;

            case LUXO:
                return (economico * 2) * 2;

            default:
                return economico;
        }
    }
}