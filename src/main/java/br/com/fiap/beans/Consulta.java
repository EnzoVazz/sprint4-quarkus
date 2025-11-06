package br.com.fiap.beans;

public class Consulta {
    private int idConsulta;
    private String data;
    private String horario;
    private Medico medico;

    public Consulta() {
    }

    public Consulta(String especialidade, int idConsulta, String data, String horario, String status) {
        this.medico = new Medico(especialidade);
        this.idConsulta = idConsulta;
        this.data = data;
        this.horario = horario;

    }

    public int getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(int idConsulta) {
        this.idConsulta = idConsulta;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }
}