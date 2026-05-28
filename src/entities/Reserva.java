package entities;

import java.time.LocalDateTime;

public class Reserva {
    private LocalDateTime entrada;
    private LocalDateTime saida;
    private Quarto quarto;
    private Fatura fatura;

    public Reserva(LocalDateTime entrada, LocalDateTime saida, Quarto quarto, Fatura fatura) {
        this.entrada = entrada;
        this.saida = saida;
        this.quarto = quarto;
        this.fatura = fatura;
    }

    public LocalDateTime getEntrada() {
        return entrada;
    }

    public void setEntrada(LocalDateTime entrada) {
        this.entrada = entrada;
    }

    public LocalDateTime getSaida() {
        return saida;
    }

    public void setSaida(LocalDateTime saida) {
        this.saida = saida;
    }

    public Quarto getQuarto() {
        return quarto;
    }

    public void setQuarto(Quarto quarto) {
        this.quarto = quarto;
    }

    public Fatura getFatura() {
        return fatura;
    }

    public void setFatura(Fatura fatura) {
        this.fatura = fatura;
    }
}
