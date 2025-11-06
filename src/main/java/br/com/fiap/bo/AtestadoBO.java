package br.com.fiap.bo;

import br.com.fiap.beans.Atestado;
import br.com.fiap.dao.AtestadoDAO;

import java.sql.SQLException;
import java.util.ArrayList;

public class AtestadoBO {
    AtestadoDAO atestadoDAO;

    //Selecionar
    public ArrayList<Atestado> selecionarBo() throws SQLException, ClassNotFoundException {
        atestadoDAO = new AtestadoDAO();
        //Regra de negocios
        return (ArrayList<Atestado>) atestadoDAO.selecionar();
    }

    //Inserir
    public void inserirBo(Atestado atestado) throws SQLException, ClassNotFoundException {
        AtestadoDAO atestadoDao = new AtestadoDAO();
        //Regra de negocios
        atestadoDao.inserir(atestado);
    }

    //Atualizar
    public void atualizarBo(Atestado atestado) throws SQLException, ClassNotFoundException {
        AtestadoDAO atestadoDao = new AtestadoDAO();
        //Regra de negocios
        atestadoDao.atualizar(atestado);
    }

    //Deletar
    public void deletarBo(int idAtestado) throws SQLException, ClassNotFoundException {
        AtestadoDAO atestadoDao = new AtestadoDAO();
        atestadoDao.deletar(idAtestado);
    }
}
