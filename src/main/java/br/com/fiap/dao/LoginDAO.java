package br.com.fiap.dao;
import br.com.fiap.beans.Login;
import br.com.fiap.conexoes.ConexaoFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LoginDAO {

    //Insert
    public String inserir(Login login) throws SQLException, ClassNotFoundException {
        String sql = "Insert into TAB_LOGIN (IDUSUARIO, EMAIL, SENHA) " +
                "VALUES(SQ_LOGIN.NEXTVAL, ?, ?)";
        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, login.getEmail());
            stmt.setString(2, login.getSenha());

            stmt.execute();
        }
        return "Login adicionado com sucesso!";
    }

    //Delete
    public String deletar(int idUsuario) throws SQLException, ClassNotFoundException {
        String sql = "Delete from TAB_LOGIN where IDUSUARIO = ?";
        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);

            stmt.execute();
        }
        return "Login excluído com sucesso!";
    }
    //UpDate
    public String atualizar (Login login) throws SQLException, ClassNotFoundException {
        String sql = "Update TAB_LOGIN set SENHA = ?, EMAIL = ? WHERE IDUSUARIO = ?";
        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, login.getSenha());
            stmt.setString(2, login.getEmail());
            stmt.setInt(3,login.getIdUsuario());

            stmt.execute();
        }
        return "Login atualizado com sucesso!";
    }
    //Select
    public List<Login> selecionar() throws SQLException, ClassNotFoundException {
        ArrayList<Login> listLogins = new ArrayList<Login>();

        String sql = "select * from TAB_LOGIN";

        try (Connection conexao = new ConexaoFactory().conexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Login objLogin = new Login();
                objLogin.setIdUsuario(rs.getInt(1));
                objLogin.setEmail(rs.getString(2));
                objLogin.setSenha(rs.getString(3));
                listLogins.add(objLogin);

            }
        }
        return listLogins;
    }

}
