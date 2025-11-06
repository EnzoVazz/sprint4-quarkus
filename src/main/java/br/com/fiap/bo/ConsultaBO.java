package br.com.fiap.bo;

import br.com.fiap.beans.Consulta;
import br.com.fiap.dao.ConsultaDAO;

import java.sql.SQLException;
import java.util.ArrayList;

public class ConsultaBO {
    ConsultaDAO consultaDAO;

    public ArrayList<Consulta> selecionarBo() throws SQLException, ClassNotFoundException {
        consultaDAO = new ConsultaDAO();
        return (ArrayList<Consulta>) consultaDAO.selecionar();
    }
    //Inserir
    public void inserirBo(Consulta consulta) throws SQLException, ClassNotFoundException {
        ConsultaDAO consultaDao = new ConsultaDAO();
        consultaDao.inserir(consulta);
    }
    //Atualizar
    public void atualizarBo(Consulta consulta) throws SQLException, ClassNotFoundException {
        ConsultaDAO consultaDao = new ConsultaDAO();
        consultaDao.atualizar(consulta);
    }
    //Deletar
    public void deletarBo(int idConsulta) throws SQLException, ClassNotFoundException {
        ConsultaDAO consultaDao = new ConsultaDAO();
        consultaDao.deletar(idConsulta);
    }
}
