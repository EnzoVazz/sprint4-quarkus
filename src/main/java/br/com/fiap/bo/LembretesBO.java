package br.com.fiap.bo;

import br.com.fiap.beans.Lembretes;
import br.com.fiap.dao.LembretesDAO;

import java.sql.SQLException;
import java.util.ArrayList;

public class LembretesBO {
    LembretesDAO lembretesDAO;

    //Selecionar
    public ArrayList<Lembretes> selecionarBo() throws SQLException, ClassNotFoundException {
        lembretesDAO = new LembretesDAO();
         return (ArrayList<Lembretes>) lembretesDAO.selecionar();
    }

    //Inserir
    public void inserirBo(Lembretes lembretes) throws SQLException, ClassNotFoundException {
        LembretesDAO lembretesDao = new LembretesDAO();
        lembretesDao.inserir(lembretes);
    }

    //Atualizar
    public void atualizarBo(Lembretes lembretes) throws SQLException, ClassNotFoundException {
        LembretesDAO lembretesDao = new LembretesDAO();
        lembretesDao.atualizar(lembretes);
    }

    //Deletar
    public void deletarBo(int idLembrete) throws SQLException, ClassNotFoundException {
        LembretesDAO lembretesDao = new LembretesDAO();
        lembretesDao.deletar(idLembrete);
    }
}
