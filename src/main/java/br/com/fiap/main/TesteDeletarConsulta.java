package br.com.fiap.main;

import br.com.fiap.beans.Consulta;
import br.com.fiap.dao.ConsultaDAO;

import javax.swing.*;
import java.sql.SQLException;

public class TesteDeletarConsulta {
    static int inteiro(String i) {
        return Integer.parseInt(JOptionPane.showInputDialog(i));
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        ConsultaDAO consultaDAO = new ConsultaDAO();

        Consulta objConsulta = new Consulta();

        objConsulta.setIdConsulta(inteiro("Informe o ID da consulta a ser deletada"));

        System.out.println(consultaDAO.deletar(objConsulta.getIdConsulta()));
    }
}
