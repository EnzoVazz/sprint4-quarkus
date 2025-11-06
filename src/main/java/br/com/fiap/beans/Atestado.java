package br.com.fiap.beans;

public class Atestado {
    private int idAtestado;
    private String motivo;
    private String justificativa;
    private int diasSolicitados;
    private String necessitaAtestadoTrabalho;

    public Atestado() {
    }

    public Atestado(int idAtestado, String motivo, String justificativa, int diasSolicitados, String necessitaAtestadoTrabalho) {
        this.idAtestado = idAtestado;
        this.motivo = motivo;
        this.justificativa = justificativa;
        this.diasSolicitados = diasSolicitados;
        this.necessitaAtestadoTrabalho = necessitaAtestadoTrabalho;
    }

    public int getIdAtestado() {
        return idAtestado;
    }

    public void setIdAtestado(int idAtestado) {
        this.idAtestado = idAtestado;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getJustificativa() {
        return justificativa;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
    }

    public int getDiasSolicitados() {
        return diasSolicitados;
    }

    public void setDiasSolicitados(int diasSolicitados) {
        this.diasSolicitados = diasSolicitados;
    }

    public String getNecessitaAtestadoTrabalho() {
        return necessitaAtestadoTrabalho;
    }

    public void setNecessitaAtestadoTrabalho(String necessitaAtestadoTrabalho) {
        this.necessitaAtestadoTrabalho = necessitaAtestadoTrabalho;
    }
}
