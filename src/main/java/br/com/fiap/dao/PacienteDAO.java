package br.com.fiap.dao;

import br.com.fiap.beans.Endereco;
import br.com.fiap.beans.Paciente;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    public String inserir(Paciente paciente) throws SQLException, ClassNotFoundException {

        String sql = "INSERT INTO TAB_PACIENTE (IDPACIENTE, NOME, EMAIL, SENHA, DATANASCIMENTO, " +
                "TELEFONE, CPF, LOGRADOURO, NUMERO, BAIRRO, CIDADE, ESTADO, CEP) " +
                "VALUES (SQ_PACIENTE.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, paciente.getNome());
            stmt.setString(2, paciente.getEmail());
            stmt.setString(3, paciente.getSenha());
            stmt.setString(4, paciente.getDataNascimento());
            stmt.setString(5, paciente.getTelefone());
            stmt.setString(6, paciente.getCpf());
            stmt.setString(7, paciente.getEndereco().getLogradouro());
            stmt.setInt(8, paciente.getEndereco().getNumero());
            stmt.setString(9, paciente.getEndereco().getBairro());
            stmt.setString(10, paciente.getEndereco().getCidade());
            stmt.setString(11, paciente.getEndereco().getEstado());
            stmt.setString(12, paciente.getEndereco().getCep());

            stmt.execute();
        }

        return "Paciente cadastrado com sucesso!";
    }


    public String deletar(int idPaciente) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM TAB_PACIENTE WHERE IDPACIENTE = ?";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idPaciente);
            stmt.execute();
        }

        return "Paciente deletado com sucesso!";
    }


    public String atualizar(Paciente paciente) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE TAB_PACIENTE SET NOME = ?, EMAIL = ?, SENHA = ?, DATANASCIMENTO = ?, " +
                "TELEFONE = ?, CPF = ?, LOGRADOURO = ?, NUMERO = ?, BAIRRO = ?, " +
                "CIDADE = ?, ESTADO = ?, CEP = ? WHERE IDPACIENTE = ?";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, paciente.getNome());
            stmt.setString(2, paciente.getEmail());
            stmt.setString(3, paciente.getSenha());
            stmt.setString(4, paciente.getDataNascimento());
            stmt.setString(5, paciente.getTelefone());
            stmt.setString(6, paciente.getCpf());
            stmt.setString(7, paciente.getEndereco().getLogradouro());
            stmt.setInt(8, paciente.getEndereco().getNumero());
            stmt.setString(9, paciente.getEndereco().getBairro());
            stmt.setString(10, paciente.getEndereco().getCidade());
            stmt.setString(11, paciente.getEndereco().getEstado());
            stmt.setString(12, paciente.getEndereco().getCep());
            stmt.setInt(13, paciente.getIdPaciente());

            stmt.execute();
        }

        return "Paciente atualizado com sucesso!";
    }


    public List<Paciente> selecionar() throws SQLException, ClassNotFoundException {
        List<Paciente> listPacientes = new ArrayList<>();
        String sql = "SELECT * FROM TAB_PACIENTE";


        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Paciente objPaciente = new Paciente();


                objPaciente.setIdPaciente(rs.getInt("IDPACIENTE"));
                objPaciente.setNome(rs.getString("NOME"));
                objPaciente.setEmail(rs.getString("EMAIL"));
                objPaciente.setSenha(rs.getString("SENHA"));
                objPaciente.setDataNascimento(rs.getString("DATANASCIMENTO"));
                objPaciente.setTelefone(rs.getString("TELEFONE"));
                objPaciente.setCpf(rs.getString("CPF"));

                Endereco objEndereco = new Endereco();
                objEndereco.setLogradouro(rs.getString("LOGRADOURO"));
                objEndereco.setNumero(rs.getInt("NUMERO"));
                objEndereco.setBairro(rs.getString("BAIRRO"));
                objEndereco.setCidade(rs.getString("CIDADE"));
                objEndereco.setEstado(rs.getString("ESTADO"));
                objEndereco.setCep(rs.getString("CEP"));

                objPaciente.setEndereco(objEndereco);
                listPacientes.add(objPaciente);
            }
        }

        return listPacientes;
    }
}