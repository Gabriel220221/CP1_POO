package br.com.fiapride.model;

public class Veiculo {

    private String dono;
    private String placa;
    private double combustivel;

    public Veiculo(String dono, String placa, double combustivelInicial) {
        setDono(dono);
        setPlaca(placa);

        if (combustivelInicial < 0) {
            this.combustivel = 0;
        } else {
            this.combustivel = combustivelInicial;
        }
    }

    public void adicionarCombustivel(double valor) {
        if (valor > 0) {
            combustivel += valor;
        } else {
            System.out.println("Valor inválido para abastecimento.");
        }
    }

    public void consumirCombustivel(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para consumo.");
            return;
        }

        if (valor > combustivel) {
            System.out.println("Combustível insuficiente.");
            return;
        }

        combustivel -= valor;
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        if (dono != null && !dono.trim().isEmpty()) {
            this.dono = dono;
        } else {
            System.out.println("Nome do dono inválido.");
        }
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa != null && !placa.trim().isEmpty()) {
            this.placa = placa;
        } else {
            System.out.println("Placa inválida.");
        }
    }

    public double getCombustivel() {
        return combustivel;
    }
}