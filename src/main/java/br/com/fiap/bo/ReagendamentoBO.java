package br.com.fiap.bo;

import br.com.fiap.beans.Reagendamento;
import br.com.fiap.dao.ReagendamentoDAO;

import java.sql.SQLException;
import java.util.ArrayList;

public class ReagendamentoBO {
    ReagendamentoDAO reagendamentoDAO;

    //Selecionar
    public ArrayList<Reagendamento> selecionarBo() throws SQLException, ClassNotFoundException {
        reagendamentoDAO = new ReagendamentoDAO();
        return (ArrayList<Reagendamento>) reagendamentoDAO.selecionar();
    }

    //Inserir
    public void inserirBo(Reagendamento reagendamento) throws SQLException, ClassNotFoundException {
        ReagendamentoDAO reagendamentoDao = new ReagendamentoDAO();
        reagendamentoDao.inserir(reagendamento);
    }

    //Atualizar
    public void atualizarBo(Reagendamento reagendamento) throws SQLException, ClassNotFoundException {
        ReagendamentoDAO reagendamentoDao = new ReagendamentoDAO();
        reagendamentoDao.atualizar(reagendamento);
    }

    //Deletar
    public void deletarBo(int idReagendamento) throws SQLException, ClassNotFoundException {
        ReagendamentoDAO reagendamentoDao = new ReagendamentoDAO();
        reagendamentoDao.deletar(idReagendamento);
    }
}
