package br.com.fiap.beans;

public class Lembretes {
    private int idLembretes;
    private String dataLembrete;
    private String meio;
    private String mensagem;

    public Lembretes() {
    }

    public Lembretes(int idLembretes, String dataLembrete, String meio, String mensagem) {
        this.idLembretes = idLembretes;
        this.dataLembrete = dataLembrete;
        this.meio = meio;
        this.mensagem = mensagem;
    }

    public int getIdLembretes() {
        return idLembretes;
    }

    public void setIdLembretes(int idLembretes) {
        this.idLembretes = idLembretes;
    }

    public String getDataLembrete() {
        return dataLembrete;
    }

    public void setDataLembrete(String dataLembrete) {
        this.dataLembrete = dataLembrete;
    }

    public String getMeio() {
        return meio;
    }

    public void setMeio(String meio) {
        this.meio = meio;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}