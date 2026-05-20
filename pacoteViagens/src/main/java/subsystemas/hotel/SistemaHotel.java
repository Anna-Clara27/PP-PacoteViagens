/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package subsystemas.hotel;

/**
 *
 * @author Anna
 */
public class SistemaHotel {
    
    public double calcularDiaria(TipoQuarto tipo) {

        double simples = 200;

        switch (tipo) {

            case EXECUTIVO:
                return simples + (simples * 1.5);

            case SUITE_PRESIDENCIAL:
                double executivo = simples + (simples * 1.5);
                return executivo + (executivo * 3);

            default:
                return simples;
        }
    }
}