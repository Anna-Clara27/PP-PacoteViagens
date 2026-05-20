/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package facade;

/**
 *
 * @author Anna
 */
import java.util.List;
import model.Cliente;
import subsystemas.aereo.ClasseVoo;
import subsystemas.aereo.SistemaPassagemAerea;
import subsystemas.carro.SistemaCarro;
import subsystemas.carro.TipoCarro;
import subsystemas.hotel.SistemaHotel;
import subsystemas.hotel.TipoQuarto;
import subsystemas.pagamento.FormaPagamento;
import subsystemas.pagamento.SistemaPagamento;

public class PacoteViagemFacade {
    
  private SistemaPassagemAerea sistemaAereo;
    private SistemaHotel sistemaHotel;
    private SistemaCarro sistemaCarro;
    private SistemaPagamento sistemaPagamento;

    public PacoteViagemFacade() {

        sistemaAereo = new SistemaPassagemAerea();
        sistemaHotel = new SistemaHotel();
        sistemaCarro = new SistemaCarro();
        sistemaPagamento = new SistemaPagamento();
    }

    public void comprarPacote(
            List<Cliente> clientes,
            String assento,
            TipoQuarto quarto,
            TipoCarro carro,
            FormaPagamento pagamento,
            int parcelas,
            int diasHotel,
            int diasCarro) {

        if (!sistemaAereo.validarAssento(assento)) {
            System.out.println("Assento inválido!");
            return;
        }

        int fileira = Integer.parseInt(assento.substring(0, assento.length() - 1));

        ClasseVoo classe = sistemaAereo.definirClasse(fileira);

        double valorPassagem = sistemaAereo.calcularPreco(classe) * clientes.size();

        double valorHotel =
                sistemaHotel.calcularDiaria(quarto)
                        * clientes.size()
                        * diasHotel;

        double valorCarro =
                sistemaCarro.calcularDiaria(carro)
                        * diasCarro;

        double valorTotal =
                valorPassagem
                        + valorHotel
                        + valorCarro;

        double valorFinal =
                sistemaPagamento.calcularValorFinal(
                        valorTotal,
                        pagamento,
                        parcelas);

        double diferenca = valorFinal - valorTotal;

        System.out.println("============== PACOTE DE VIAGEM ==============");

        System.out.println("\nCLIENTES:");

        for (Cliente cliente : clientes) {
            System.out.println(cliente);
        }

        System.out.println("\n===== DADOS DA VIAGEM =====");

        System.out.println("Assento: " + assento);
        System.out.println("Tipo Assento: "
                + sistemaAereo.descricaoAssento(assento));

        System.out.println("Classe do voo: " + classe);

        System.out.println("Quarto Hotel: " + quarto);

        System.out.println("Carro: " + carro);

        System.out.println("Forma Pagamento: " + pagamento);

        if (pagamento == FormaPagamento.CREDITO) {
            System.out.println("Parcelas: " + parcelas + "x");
        }

        System.out.println("\n===== VALORES =====");

        System.out.println("Valor Passagem: R$ " + valorPassagem);

        System.out.println("Valor Hotel: R$ " + valorHotel);

        System.out.println("Valor Carro: R$ " + valorCarro);

        System.out.println("Valor Bruto: R$ " + valorTotal);

        if (diferenca < 0) {
            System.out.println("Desconto: R$ " + Math.abs(diferenca));
        } else if (diferenca > 0) {
            System.out.println("Acrescimo: R$ " + diferenca);
        }

        System.out.println("Valor Final: R$ " + valorFinal);

        System.out.println("==============================================");
    }
}