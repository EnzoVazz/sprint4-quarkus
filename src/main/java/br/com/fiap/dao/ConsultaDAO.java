package br.com.fiap.dao;
import br.com.fiap.beans.Consulta;
import br.com.fiap.beans.Medico;
import br.com.fiap.conexoes.ConexaoFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    //Insert
    public String inserir(Consulta consulta) throws SQLException, ClassNotFoundException {
        String sql = "Insert into TAB_CONSULTA (IDCONSULTA, DATA, HORARIO, " + "ESPECIALIDADE) " +
                "VALUES(SQ_CONSULTA.NEXTVAL, ?, ?, ?)";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)){

            stmt.setString(1, consulta.getData());
            stmt.setString(2, consulta.getHorario());
            stmt.setString(3, consulta.getMedico().getEspecialidade());

            stmt.execute();
        }

        return "Consulta adicionada com sucesso!";
    }

    //Delete
    public String deletar(int idConsulta) throws SQLException, ClassNotFoundException {
        String sql = "Delete from TAB_CONSULTA where IDCONSULTA = ?";
        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setInt(1, idConsulta);

            stmt.execute();
        }
        return "Consulta deletada com sucesso!";
    }

    //UpDate
    public String atualizar (Consulta consulta) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE TAB_CONSULTA set DATA = ?, HORARIO = ?, " + "ESPECIALIDADE = ? where IDCONSULTA = ? ";
        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, consulta.getData());
            stmt.setString(2, consulta.getHorario());
            stmt.setString(3, consulta.getMedico().getEspecialidade());
            stmt.setInt(4, consulta.getIdConsulta());

            stmt.execute();
        }
        return "Consulta atualizada com sucesso!";
    }

    //Select
    public List<Consulta> selecionar() throws SQLException, ClassNotFoundException {
        ArrayList<Consulta> listConsultas = new ArrayList<>();

        String sql = "select * from TAB_CONSULTA";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()){
                Consulta objConsulta = new Consulta();
                objConsulta.setIdConsulta(rs.getInt(1));
                objConsulta.setData(rs.getString(2));
                objConsulta.setHorario(rs.getString(3));

                Medico objMedico = new Medico();
                objMedico.setEspecialidade(rs.getString(4));
                listConsultas.add(objConsulta);
                objConsulta.setMedico(objMedico);

            }
        }

        return listConsultas;
    }

}
