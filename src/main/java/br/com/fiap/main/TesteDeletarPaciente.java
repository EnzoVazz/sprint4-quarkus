package br.com.fiap.main;

import br.com.fiap.beans.Paciente;
import br.com.fiap.dao.PacienteDAO;

import javax.swing.*;
import java.sql.SQLException;

public class TesteDeletarPaciente {
    static int inteiro(String i) {return Integer.parseInt(JOptionPane.showInputDialog(i));}
    public static void main(String[] args) throws SQLException,ClassNotFoundException {
        //Instanciar objetos
        PacienteDAO pacienteDAO = new PacienteDAO();
        Paciente objPaciente = new Paciente();
        objPaciente.setIdPaciente(inteiro("Informe o ID do paciente a ser deletado"));
        System.out.println(pacienteDAO.deletar(objPaciente.getIdPaciente()));
    }
}
