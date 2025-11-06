package br.com.fiap.beans;

public class PlanoSaude {
    private String nomePlano;
    private int numeroCarteirinha;
    private String validade;

    public PlanoSaude() {
    }

    public PlanoSaude(String nomePlano, int numeroCarteirinha, String validade) {
        this.nomePlano = nomePlano;
        this.numeroCarteirinha = numeroCarteirinha;
        this.validade = validade;
    }

    public String getNomePlano() {
        return nomePlano;
    }

    public void setNomePlano(String nomePlano) {
        this.nomePlano = nomePlano;
    }

    public int getNumeroCarteirinha() {
        return numeroCarteirinha;
    }

    public void setNumeroCarteirinha(int numeroCarteirinha) {
        this.numeroCarteirinha = numeroCarteirinha;
    }

    public String getValidade() {
        return validade;
    }

    public void setValidade(String validade) {
        this.validade = validade;
    }
}
