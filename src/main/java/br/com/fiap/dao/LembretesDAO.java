package br.com.fiap.dao;
import br.com.fiap.beans.Lembretes;
import br.com.fiap.conexoes.ConexaoFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LembretesDAO {

    //Insert
    public String inserir(Lembretes lembretes) throws SQLException, ClassNotFoundException {
        String sql = "Insert into TAB_LEMBRETES (IDLEMBRETES, DATALEMBRETE, MEIO, MENSAGEM) " +
                "VALUES(SQ_LEMBRETES.NEXTVAL, ?, ?, ?)";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, lembretes.getDataLembrete());
            stmt.setString(2, lembretes.getMeio());
            stmt.setString(3, lembretes.getMensagem());

            stmt.execute();
        }
        return "Lembrete adicionado com sucesso!";
    }

    //Delete
    public String deletar(int idLembretes) throws SQLException, ClassNotFoundException {
        String sql = "Delete from TAB_LEMBRETES where IDLEMBRETES = ?";
        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idLembretes);

            stmt.execute();
        }
        return "Lembrete excluído com sucesso!";
    }

    //UpDate
    public String atualizar (Lembretes lembretes) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE TAB_LEMBRETES set DATALEMBRETE = ?, MEIO = ?, MENSAGEM = ? where IDLEMBRETES = ? ";
        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, lembretes.getDataLembrete());
            stmt.setString(2, lembretes.getMeio());
            stmt.setString(3, lembretes.getMensagem());
            stmt.setInt(4, lembretes.getIdLembretes());

            stmt.execute();
        }
        return "Lembrete atualizado com sucesso!";
    }

    //Select
    public List<Lembretes> selecionar() throws SQLException, ClassNotFoundException {
        ArrayList<Lembretes> listLembretes = new ArrayList<Lembretes>();

        String sql = "select * from TAB_LEMBRETES";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Lembretes objLembretes = new Lembretes();
                objLembretes.setIdLembretes(rs.getInt(1));
                objLembretes.setDataLembrete(rs.getString(2));
                objLembretes.setMeio(rs.getString(3));
                objLembretes.setMensagem(rs.getString(4));
                listLembretes.add(objLembretes);

            }
        }
        return listLembretes;
    }
}
