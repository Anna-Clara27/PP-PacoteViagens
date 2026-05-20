/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main;

/**
 *
 * @author Anna
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import facade.PacoteViagemFacade;
import model.Cliente;
import subsystemas.carro.TipoCarro;
import subsystemas.hotel.TipoQuarto;
import subsystemas.pagamento.FormaPagamento;

public class PacoteViagens {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        PacoteViagemFacade facade = new PacoteViagemFacade();

        List<Cliente> clientes = new ArrayList<>();

        System.out.println("===== SISTEMA DE PACOTE DE VIAGENS =====");

        System.out.print("Quantidade de pessoas: ");
        int qtd = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < qtd; i++) {

            System.out.println("\nCliente " + (i + 1));

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("CPF: ");
            String cpf = sc.nextLine();

            clientes.add(new Cliente(nome, cpf));
        }

        System.out.print("\nEscolha o assento (Ex: 1A): ");
        String assento = sc.nextLine().toUpperCase();

        System.out.println("\nTipos de quarto:");
        System.out.println("1 - Simples");
        System.out.println("2 - Executivo");
        System.out.println("3 - Suite Presidencial");

        System.out.print("Escolha: ");
        int opcaoQuarto = sc.nextInt();

        TipoQuarto quarto;

        switch (opcaoQuarto) {

            case 2:
                quarto = TipoQuarto.EXECUTIVO;
                break;

            case 3:
                quarto = TipoQuarto.SUITE_PRESIDENCIAL;
                break;

            default:
                quarto = TipoQuarto.SIMPLES;
        }

        System.out.println("\nTipos de carro:");
        System.out.println("1 - Economico");
        System.out.println("2 - Executivo");
        System.out.println("3 - Luxo");

        System.out.print("Escolha: ");
        int opcaoCarro = sc.nextInt();

        TipoCarro carro;

        switch (opcaoCarro) {

            case 2:
                carro = TipoCarro.EXECUTIVO;
                break;

            case 3:
                carro = TipoCarro.LUXO;
                break;

            default:
                carro = TipoCarro.ECONOMICO;
        }

        System.out.print("\nQuantidade de diarias do hotel: ");
        int diasHotel = sc.nextInt();

        System.out.print("Quantidade de diarias do carro: ");
        int diasCarro = sc.nextInt();

        System.out.println("\nFormas de pagamento:");
        System.out.println("1 - PIX");
        System.out.println("2 - BOLETO");
        System.out.println("3 - DEBITO");
        System.out.println("4 - CREDITO");

        System.out.print("Escolha: ");
        int opcaoPagamento = sc.nextInt();

        FormaPagamento pagamento;

        switch (opcaoPagamento) {

            case 2:
                pagamento = FormaPagamento.BOLETO;
                break;

            case 3:
                pagamento = FormaPagamento.DEBITO;
                break;

            case 4:
                pagamento = FormaPagamento.CREDITO;
                break;

            default:
                pagamento = FormaPagamento.PIX;
        }

        int parcelas = 1;

        if (pagamento == FormaPagamento.CREDITO) {

            System.out.print("Quantidade de parcelas (ate 6x): ");
            parcelas = sc.nextInt();

            if (parcelas < 1 || parcelas > 6) {
                parcelas = 1;
            }
        }

        facade.comprarPacote(
                clientes,
                assento,
                quarto,
                carro,
                pagamento,
                parcelas,
                diasHotel,
                diasCarro);

        sc.close();
    }
}