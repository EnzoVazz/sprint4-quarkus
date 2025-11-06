package br.com.fiap.beans;

public class Medico {
    private String especialidade;

    public Medico() {
    }

    public Medico(String especialidade) {

        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }


}