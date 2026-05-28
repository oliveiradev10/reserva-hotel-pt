package entities;

import enums.TipoDeQuarto;

public class Quarto {
    private TipoDeQuarto tipoDeQuarto;
    private double precoPorNoite;

    public Quarto(TipoDeQuarto tipoDeQuarto, double precoPorNoite) {
        this.tipoDeQuarto = tipoDeQuarto;
        this.precoPorNoite = precoPorNoite;
    }

    public TipoDeQuarto getTipoDeQuarto() {
        return tipoDeQuarto;
    }

    public void setTipoDeQuarto(TipoDeQuarto tipoDeQuarto) {
        this.tipoDeQuarto = tipoDeQuarto;
    }

    public double getPrecoPorNoite() {
        return precoPorNoite;
    }

    public void setPrecoPorNoite(double precoPorNoite) {
        this.precoPorNoite = precoPorNoite;
    }
}
