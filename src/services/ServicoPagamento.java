package services;


import entities.Reserva;
import enums.FormaDePagamento;
import java.time.Duration;

import static enums.FormaDePagamento.DEBITO;

public class ServicoPagamento {

    public double calcularPagamento(Reserva reserva, FormaDePagamento formaDePagamento) {

        Duration duration = Duration.between(reserva.getEntrada(), reserva.getSaida());

        long quantidadeDias = duration.toDays();

        double precoPorNoite = reserva.getQuarto().getPrecoPorNoite();

        double pagamentoBasico = quantidadeDias * precoPorNoite;
        double pagamentoTotal;

        if (formaDePagamento == DEBITO) {
            pagamentoTotal = pagamentoBasico - (pagamentoBasico * 0.10);
        } else {
            pagamentoTotal = pagamentoBasico + (pagamentoBasico * 0.10);

        }

        return pagamentoTotal;


    }

}
