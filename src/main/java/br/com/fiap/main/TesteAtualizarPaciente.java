package br.com.fiap.main;

import br.com.fiap.beans.Endereco;
import br.com.fiap.beans.Paciente;
import br.com.fiap.dao.PacienteDAO;

import javax.swing.*;
import java.sql.SQLException;

public class TesteAtualizarPaciente {
    static String texto(String t) {return JOptionPane.showInputDialog(t);}
    static int inteiro(String i) {return Integer.parseInt(JOptionPane.showInputDialog(i));}
    static double real(String j) {return Double.parseDouble(JOptionPane.showInputDialog(j));}
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        //Instanciar objetos
        PacienteDAO pacienteDAO = new PacienteDAO();
        Paciente objPaciente = new Paciente();
        objPaciente.setIdPaciente(inteiro("informe o id do paciente que sera atualizado"));
        objPaciente.setNome(texto("Nome"));
        objPaciente.setEmail(texto("Email"));
        objPaciente.setSenha(texto("Senha"));
        objPaciente.setDataNascimento(texto("Data de Nascimento"));
        objPaciente.setTelefone(texto("Telefone"));
        objPaciente.setCpf(texto("CPF"));

        Endereco objEndereco = new Endereco();
        objEndereco.setLogradouro(texto("Logradouro"));
        objEndereco.setNumero(inteiro("Número"));
        objEndereco.setBairro(texto("Bairro"));
        objEndereco.setCidade(texto("Cidade"));
        objEndereco.setEstado(texto("Estado"));
        objEndereco.setCep(texto("CEP"));

        objPaciente.setEndereco(objEndereco);
        System.out.println(pacienteDAO.atualizar(objPaciente));
    }
}
