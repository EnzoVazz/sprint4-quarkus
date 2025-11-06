package br.com.fiap.beans;

public class Reagendamento {
    private int idReagendamento;
    private int idConsultaAnterior;
    private String novaData;
    private String atendimentoMesmoMedico;
    private String motivoRetorno;

    public Reagendamento() {
    }

    public Reagendamento(int idReagendamento, int idConsultaAnterior, String novaData, String atendimentoMesmoMedico, String motivoRetorno) {
        this.idReagendamento = idReagendamento;
        this.idConsultaAnterior = idConsultaAnterior;
        this.novaData = novaData;
        this.atendimentoMesmoMedico = atendimentoMesmoMedico;
        this.motivoRetorno = motivoRetorno;
    }

    public int getIdReagendamento() {
        return idReagendamento;
    }

    public void setIdReagendamento(int idReagendamento) {
        this.idReagendamento = idReagendamento;
    }

    public int getIdConsultaAnterior() {
        return idConsultaAnterior;
    }

    public void setIdConsultaAnterior(int idConsultaAnterior) {
        this.idConsultaAnterior = idConsultaAnterior;
    }

    public String getNovaData() {
        return novaData;
    }

    public void setNovaData(String novaData) {
        this.novaData = novaData;
    }

    public String getAtendimentoMesmoMedico() {
        return atendimentoMesmoMedico;
    }

    public void setAtendimentoMesmoMedico(String atendimentoMesmoMedico) {
        this.atendimentoMesmoMedico = atendimentoMesmoMedico;
    }

    public String getMotivoRetorno() {
        return motivoRetorno;
    }

    public void setMotivoRetorno(String motivoRetorno) {
        this.motivoRetorno = motivoRetorno;
    }
}
