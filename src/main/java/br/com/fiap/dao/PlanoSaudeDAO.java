package br.com.fiap.dao;
import br.com.fiap.beans.PlanoSaude;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PlanoSaudeDAO {

    //Insert
    public String inserir(PlanoSaude planoSaude) throws SQLException, ClassNotFoundException {
        String sql = "Insert into TAB_PLANOSAUDE(NUMEROCARTEIRINHA, NOMEPLANO, VALIDADE) " +
                "VALUES(SQ_PLANO.NEXTVAL, ?, ?)";
        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, planoSaude.getNomePlano());
            stmt.setString(2, planoSaude.getValidade());

            stmt.execute();
        }
        return "Plano de saúde cadastrado com sucesso!";
    }
    //Delete
    public String deletar(int numeroCarteirinha) throws SQLException, ClassNotFoundException {
        String sql = "Delete from TAB_PLANOSAUDE where NUMEROCARTEIRINHA = ?";
        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, numeroCarteirinha);

            stmt.execute();
        }
        return "Plano de saúde removido com sucesso!";
    }
    //UpDate
    public String atualizar (PlanoSaude planoSaude) throws SQLException, ClassNotFoundException {
        String sql = "Update TAB_PLANOSAUDE set NOMEPLANO = ?, VALIDADE = ? where NUMEROCARTEIRINHA = ? ";
        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, planoSaude.getNomePlano());
            stmt.setString(2, planoSaude.getValidade());
            stmt.setInt(3, planoSaude.getNumeroCarteirinha());

            stmt.execute();
        }
        return "Plano de saúde atualizado com sucesso!";
    }
    //Select
    public List<PlanoSaude> selecionar() throws SQLException, ClassNotFoundException {
        ArrayList<PlanoSaude> listPlanoSaude = new ArrayList<PlanoSaude>();

        String sql = "select * from TAB_PLANOSAUDE";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                PlanoSaude objPlanoSaude = new PlanoSaude();
                objPlanoSaude.setNumeroCarteirinha(rs.getInt(1));
                objPlanoSaude.setNomePlano(rs.getString(2));
                objPlanoSaude.setValidade(rs.getString(3));
                listPlanoSaude.add(objPlanoSaude);

            }
        }
        return listPlanoSaude;
    }
}
