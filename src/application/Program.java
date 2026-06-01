package application;

import entities.Fatura;
import entities.Quarto;
import entities.Reserva;
import enums.FormaDePagamento;
import enums.TipoDeQuarto;
import services.ServicoPagamento;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("SEJAM BEM VINDOS!!!");
        System.out.println("QUAL QUARTO O(A) SENHOR(A) DESEJA? (TOP/BASICO) ");
        String quarto = sc.nextLine();

        TipoDeQuarto tipoDeQuarto = TipoDeQuarto.valueOf(quarto);
        double precoPorNoite;
        if (tipoDeQuarto == TipoDeQuarto.TOP) {
            precoPorNoite = 500.0;
        } else {
            precoPorNoite = 250.0;
        }


        Quarto hotelQuarto = new Quarto(tipoDeQuarto, precoPorNoite);


        System.out.println("Informe sua data de entrada? (dd/MM/yyyy HH:mm) ");
        LocalDateTime entrada = LocalDateTime.parse(sc.nextLine(), fmt);
        System.out.println("Informe sua data de saida? (dd/MM/yyyy HH:mm) ");
        LocalDateTime saida = LocalDateTime.parse(sc.nextLine(), fmt);




        System.out.println("Qual será a forma de pagamento, DEBITO OU CREDITO? ");
        String pagcartao = sc.nextLine();

        FormaDePagamento formaDePagamento = FormaDePagamento.valueOf(pagcartao);
        ServicoPagamento service = new ServicoPagamento();

        Reserva reserva = new Reserva( entrada, saida, hotelQuarto, null);


        double total = service.calcularPagamento(reserva, formaDePagamento);

        double precoDiaria = reserva.getQuarto().getPrecoPorNoite();

        Duration duration = Duration.between(
                reserva.getEntrada(),
                reserva.getSaida()
        );

        long qntDiarias = duration.toDays();


        double pagamentoBasico;
        double imposto;
        pagamentoBasico = qntDiarias * precoDiaria;
        imposto = total - pagamentoBasico;
        Fatura fatura = new Fatura(pagamentoBasico, imposto, total);
        reserva.setFatura(fatura);





        System.out.println("===== FATURA =====");
        System.out.println("Entrada: " + reserva.getEntrada());
        System.out.println("Saída: " + reserva.getSaida());
        System.out.println("Quarto: " + reserva.getQuarto().getTipoDeQuarto());

        System.out.println("Quantidade de diárias: " + qntDiarias);
        System.out.println("Valor da diária: " + precoDiaria);

        System.out.println("Pagamento básico: " + reserva.getFatura().getPagamentoBasico());
        System.out.println("Imposto: " + reserva.getFatura().getImposto());
        System.out.println("Pagamento total: " + reserva.getFatura().getPagamentoTotal());




        sc.close();

    }
}
