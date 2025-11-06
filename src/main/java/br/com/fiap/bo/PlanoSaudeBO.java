package br.com.fiap.bo;

import br.com.fiap.beans.PlanoSaude;
import br.com.fiap.dao.PlanoSaudeDAO;

import java.sql.SQLException;
import java.util.ArrayList;

public class PlanoSaudeBO {
    PlanoSaudeDAO planoSaudeDAO;

    //Selecionar
    public ArrayList<PlanoSaude> selecionarBo() throws SQLException, ClassNotFoundException {
        planoSaudeDAO = new PlanoSaudeDAO();
        return (ArrayList<PlanoSaude>) planoSaudeDAO.selecionar();
    }

    //Inserir
    public void inserirBo(PlanoSaude planoSaude) throws SQLException, ClassNotFoundException {
        PlanoSaudeDAO planoSaudeDao = new PlanoSaudeDAO();
        planoSaudeDao.inserir(planoSaude);
    }

    //Atualizar
    public void atualizarBo(PlanoSaude planoSaude) throws SQLException, ClassNotFoundException {
        PlanoSaudeDAO planoSaudeDao = new PlanoSaudeDAO();
        planoSaudeDao.atualizar(planoSaude);
    }

    //Deletar
    public void deletarBo(int numeroCarteirinha) throws SQLException, ClassNotFoundException {
        PlanoSaudeDAO planoSaudeDao = new PlanoSaudeDAO();
        planoSaudeDao.deletar(numeroCarteirinha);
    }
}
