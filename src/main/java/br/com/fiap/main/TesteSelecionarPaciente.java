package br.com.fiap.main;

import br.com.fiap.beans.Paciente;
import br.com.fiap.dao.PacienteDAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TesteSelecionarPaciente {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        PacienteDAO pacienteDAO = new PacienteDAO();


        List<Paciente> listaPacientes = (ArrayList<Paciente>)pacienteDAO.selecionar();

        if (listaPacientes != null) {
            for (Paciente a : listaPacientes) {
                System.out.println(
                        "ID: " + a.getIdPaciente() + "\n" +
                                "Nome: " + a.getNome() + "\n" +
                                "Email: " + a.getEmail() + "\n" +
                                "Senha: " + a.getSenha() + "\n" +
                                "Data de Nascimento: " + a.getDataNascimento() + "\n" +
                                "Telefone: " + a.getTelefone() + "\n" +
                                "CPF: " + a.getCpf() + "\n" +
                                "Endereço: " + "\n"+
                                "Logradouro: "+a.getEndereco().getLogradouro() + ", " +
                                "Número: "+a.getEndereco().getNumero() + " - " +
                                "Bairro: "+a.getEndereco().getBairro() + ", " +
                                "Cidade: "+a.getEndereco().getCidade() + " - " +
                                "Estado: " +a.getEndereco().getEstado() + ", " +
                                "CEP: "+ a.getEndereco().getCep() +
                                "\n-----------------------------\n"
                );
            }
        } else {
            System.out.println("Nenhum paciente encontrado.");
        }
    }
}
