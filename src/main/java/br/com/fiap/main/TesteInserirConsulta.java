package br.com.fiap.main;

import br.com.fiap.beans.Consulta;
import br.com.fiap.beans.Medico;
import br.com.fiap.dao.ConsultaDAO;

import javax.swing.*;
import java.sql.SQLException;

public class TesteInserirConsulta {

    static String texto (String t) {
        return JOptionPane.showInputDialog(t);
    }

    static int inteiro(String i) {
        return Integer.parseInt(JOptionPane.showInputDialog(i));
    }


    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        ConsultaDAO consultaDAO = new ConsultaDAO();

        Consulta objConsulta = new Consulta();

        objConsulta.setIdConsulta(inteiro("ID da consulta"));
        objConsulta.setData(texto("Data da consulta"));
        objConsulta.setHorario(texto("Horário da consulta"));
        Medico objMedico = new Medico();
        objMedico.setEspecialidade(texto("Especialista"));

        objConsulta.setMedico(objMedico);

        System.out.println(consultaDAO.inserir(objConsulta));


    }
}
