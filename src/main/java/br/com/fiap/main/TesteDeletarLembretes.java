package br.com.fiap.main;

import br.com.fiap.beans.Lembretes;
import br.com.fiap.dao.LembretesDAO;

import javax.swing.*;
import java.sql.SQLException;

public class TesteDeletarLembretes {
    static int inteiro(String i) {
        return Integer.parseInt(JOptionPane.showInputDialog(i));
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        LembretesDAO lembretesDAO = new LembretesDAO();

        Lembretes objlembretes = new Lembretes();

        objlembretes.setIdLembretes(inteiro("Informe o ID do lembrete a ser deletado"));

        System.out.println(lembretesDAO.deletar(objlembretes.getIdLembretes()));
    }

}
