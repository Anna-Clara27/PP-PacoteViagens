/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package subsystemas.pagamento;

/**
 *
 * @author Anna
 */
public class SistemaPagamento {
   
    public double calcularValorFinal(double valor, FormaPagamento forma, int parcelas) {

        switch (forma) {

            case PIX:
                return valor - (valor * 0.10);

            case BOLETO:
                return valor - (valor * 0.05);

            case CREDITO:

                if (parcelas > 1) {

                    double juros = (parcelas - 1) * 0.0399;
                    return valor + (valor * juros);
                }

                return valor;

            default:
                return valor;
        }
    }
}