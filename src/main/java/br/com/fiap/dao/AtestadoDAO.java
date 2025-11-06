package br.com.fiap.dao;

import br.com.fiap.beans.Atestado;

import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AtestadoDAO {

    //Insert
    public String inserir(Atestado atestado) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO TAB_ATESTADO (IDATESTADO, MOTIVO, JUSTIFICATIVA, DIASSOLICICTADOS, NECESSITAATESTADOTRABALHO) " +
                "VALUES (SQ_ATESTADO.NEXTVAL, ?, ?, ?, ?)";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, atestado.getMotivo());
            stmt.setString(2, atestado.getJustificativa());
            stmt.setInt(3, atestado.getDiasSolicitados());
            stmt.setString(4, atestado.getNecessitaAtestadoTrabalho());

            stmt.execute();
        }
        return "Atestado registrado com sucesso!";
    }

    //Delete
    public String deletar(int idAtestado) throws SQLException, ClassNotFoundException {
        String sql = "Delete from TAB_ATESTADO where IDATESTADO = ?";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idAtestado);

            stmt.execute();
        }
        return "Atestado removido com sucesso!";
    }

    //UpDate
    public String atualizar (Atestado atestado) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE TAB_ATESTADO SET MOTIVO = ?, JUSTIFICATIVA = ?, " +
                "DIASSOLICICTADOS = ?, NECESSITAATESTADOTRABALHO = ? " +
                "WHERE IDATESTADO = ?";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, atestado.getMotivo());
            stmt.setString(2, atestado.getJustificativa());
            stmt.setInt(3, atestado.getDiasSolicitados());
            stmt.setString(4, atestado.getNecessitaAtestadoTrabalho());
            stmt.setInt(5, atestado.getIdAtestado());

            stmt.execute();
        }
        return "Atestado atualizado com sucesso!";
    }
    //Select
    public List<Atestado> selecionar() throws SQLException, ClassNotFoundException {
        List<Atestado> listAtestados = new ArrayList<>();

        String sql = "SELECT * from TAB_ATESTADO";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()){
                Atestado objAtestado = new Atestado();
                objAtestado.setIdAtestado(rs.getInt(1));
                objAtestado.setMotivo(rs.getString(2));
                objAtestado.setJustificativa(rs.getString(3));
                objAtestado.setDiasSolicitados(rs.getInt(4));
                objAtestado.setNecessitaAtestadoTrabalho(rs.getString(5));
                listAtestados.add(objAtestado);

            }
        }

        return listAtestados;
    }
}
