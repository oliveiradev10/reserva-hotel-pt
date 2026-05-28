package entities;

public class Fatura {
    private double pagamentoBasico;
    private double imposto;
    private double pagamentoTotal;

    public Fatura(double pagamentoBasico, double imposto, double pagamentoTotal) {
        this.pagamentoBasico = pagamentoBasico;
        this.imposto = imposto;
        this.pagamentoTotal = pagamentoTotal;
    }

    public double getPagamentoBasico() {
        return pagamentoBasico;
    }

    public void setPagamentoBasico(double pagamentoBasico) {
        this.pagamentoBasico = pagamentoBasico;
    }

    public double getImposto() {
        return imposto;
    }

    public void setImposto(double imposto) {
        this.imposto = imposto;
    }

    public double getPagamentoTotal() {
        return pagamentoTotal;
    }

    public void setPagamentoTotal(double pagamentoTotal) {
        this.pagamentoTotal = pagamentoTotal;
    }
}
