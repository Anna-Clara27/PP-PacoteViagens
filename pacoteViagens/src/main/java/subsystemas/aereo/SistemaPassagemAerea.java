/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package subsystemas.aereo;

/**
 *
 * @author Anna
 */
public class SistemaPassagemAerea {
    
    public ClasseVoo definirClasse(int fileira) {

        if (fileira >= 1 && fileira <= 3) {
            return ClasseVoo.PRIMEIRA_CLASSE;
        } else if (fileira >= 4 && fileira <= 8) {
            return ClasseVoo.EXECUTIVA;
        } else {
            return ClasseVoo.ECONOMICA;
        }
    }

    public double calcularPreco(ClasseVoo classe) {

        double economica = 500;

        switch (classe) {

            case EXECUTIVA:
                return economica + (economica * 2.5);

            case PRIMEIRA_CLASSE:
                double executiva = economica + (economica * 2.5);
                return executiva + (executiva * 1.5);

            default:
                return economica;
        }
    }

    public boolean validarAssento(String assento) {

        try {

            int fileira = Integer.parseInt(assento.substring(0, assento.length() - 1));

            char letra = assento.charAt(assento.length() - 1);

            return fileira >= 1 && fileira <= 32 &&
                    letra >= 'A' && letra <= 'F';

        } catch (Exception e) {
            return false;
        }
    }

    public String descricaoAssento(String assento) {

        char letra = assento.charAt(assento.length() - 1);

        switch (letra) {

            case 'A':
            case 'F':
                return "Janela";

            case 'B':
            case 'E':
                return "Meio";

            default:
                return "Corredor";
        }
    }
}