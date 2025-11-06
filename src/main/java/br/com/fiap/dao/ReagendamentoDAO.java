package br.com.fiap.dao;


import br.com.fiap.beans.Reagendamento;
import br.com.fiap.conexoes.ConexaoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReagendamentoDAO {

    //Insert
    public String inserir(Reagendamento reagendamento) throws SQLException, ClassNotFoundException {
        String sql = "Insert into TAB_REAGENDAMENTO(IDREAGENDAMENTO, IDCONSULTAANTERIOR, NOVADATA, ATENDIMENTOMESMOMEDICO, MOTIVORETORNO) " +
                "VALUES(SQ_REAGENDAMENTO.NEXTVAL, ?, ?, ?, ?)";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, reagendamento.getIdConsultaAnterior());
            stmt.setString(2, reagendamento.getNovaData());
            stmt.setString(3, reagendamento.getAtendimentoMesmoMedico());
            stmt.setString(4, reagendamento.getMotivoRetorno());

            stmt.execute();
        }
        return "Reagendamento marcado com sucesso!";
    }
    //Delete
    public String deletar(int idReagendamento) throws SQLException, ClassNotFoundException {
        String sql = "Delete from TAB_REAGENDAMENTO where IDREAGENDAMENTO = ?";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idReagendamento);

            stmt.execute();
        }
        return "Reagendamento excluído com sucesso!";
    }
    //UpDate
    public String atualizar (Reagendamento reagendamento) throws SQLException, ClassNotFoundException {
        String sql = "Update TAB_REAGENDAMENTO set IDCONSULTAANTERIOR = ?, NOVADATA = ?, ATENDIMENTOMESMOMEDICO = ?, MOTIVORETORNO = ?  where IDREAGENDAMENTO = ? ";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1,reagendamento.getIdConsultaAnterior());
            stmt.setString(2, reagendamento.getNovaData());
            stmt.setString(3, reagendamento.getAtendimentoMesmoMedico());
            stmt.setString(4, reagendamento.getMotivoRetorno());
            stmt.setInt(5, reagendamento.getIdReagendamento());

            stmt.execute();
        }
        return "Reagendamento atualizado com sucesso!";
    }
    //Select
    public List<Reagendamento> selecionar() throws SQLException, ClassNotFoundException {
        ArrayList<Reagendamento> listReagendamentos = new ArrayList<Reagendamento>();

        String sql = "select * from TAB_REAGENDAMENTO";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Reagendamento objReagendamento = new Reagendamento();
                objReagendamento.setIdReagendamento(rs.getInt(1));
                objReagendamento.setIdConsultaAnterior(rs.getInt(2));
                objReagendamento.setNovaData(rs.getString(3));
                objReagendamento.setAtendimentoMesmoMedico(rs.getString(4));
                objReagendamento.setMotivoRetorno(rs.getString(5));
                listReagendamentos.add(objReagendamento);
            }
        }
        return listReagendamentos;
    }
}
