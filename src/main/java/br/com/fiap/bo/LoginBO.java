package br.com.fiap.bo;

import br.com.fiap.beans.Login;
import br.com.fiap.dao.LoginDAO;

import java.sql.SQLException;
import java.util.ArrayList;

public class LoginBO {
    LoginDAO loginDAO;

    //Selecionar
    public ArrayList<Login> selecionarBo() throws SQLException, ClassNotFoundException {
        loginDAO = new LoginDAO();
        return (ArrayList<Login>) loginDAO.selecionar();
    }

    //Inserir
    public void inserirBo(Login login) throws SQLException, ClassNotFoundException {
        LoginDAO loginDao = new LoginDAO();
        loginDao.inserir(login);
    }

    //Atualizar
    public void atualizarBo(Login login) throws SQLException, ClassNotFoundException {
        LoginDAO loginDao = new LoginDAO();
        loginDao.atualizar(login);
    }

    //Deletar
    public void deletarBo(int idUsuario) throws SQLException, ClassNotFoundException {
        LoginDAO loginDao = new LoginDAO();
        loginDao.deletar(idUsuario);
    }
}
