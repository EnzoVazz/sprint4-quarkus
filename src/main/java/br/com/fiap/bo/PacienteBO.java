package br.com.fiap.bo;

import br.com.fiap.beans.Paciente;
import br.com.fiap.dao.PacienteDAO;

import java.sql.SQLException;
import java.util.ArrayList;

public class PacienteBO {
    PacienteDAO pacienteDAO;

    //Selecionar
    public ArrayList<Paciente> selecionarBo() throws SQLException, ClassNotFoundException {
        pacienteDAO = new PacienteDAO();
        //Regra de negocios

        return (ArrayList<Paciente>) pacienteDAO.selecionar();
    }

    //Inserir
    public void inserirBo(Paciente paciente) throws SQLException, ClassNotFoundException {
        PacienteDAO pacienteDao = new PacienteDAO();
        //Regra de negocios
        pacienteDao.inserir(paciente);
    }

    //Atualizar
    public void atualizarBo(Paciente paciente) throws SQLException, ClassNotFoundException {
        PacienteDAO pacienteDao = new PacienteDAO();
        pacienteDao.atualizar(paciente);
    }

    //Deletar
    public void deletarBo(int idPaciente) throws SQLException, ClassNotFoundException {
        PacienteDAO pacienteDao = new PacienteDAO();
        pacienteDao.deletar(idPaciente);
    }
}
