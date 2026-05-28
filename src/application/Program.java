package application;

import entities.Quarto;
import entities.Reserva;
import enums.FormaDePagamento;
import enums.TipoDeQuarto;
import services.ServicoPagamento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.print("SEJAM BEM VINDOS!!!");
        System.out.println("QUAL QUARTO O(A) SENHOR(A) DESEJA? (TOP/BASICO) ");
        String quarto = sc.nextLine();

        TipoDeQuarto tipoDeQuarto = TipoDeQuarto.valueOf(quarto);
        double precoPorNoite;
        if(tipoDeQuarto == TipoDeQuarto.TOP){
            precoPorNoite = 500.0;
        } else  {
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

        Reserva reserva = new Reserva(entrada, saida, quarto);

        service.calcularPagamento(reserva, formaDePagamento);





        sc.close();

    }
}
