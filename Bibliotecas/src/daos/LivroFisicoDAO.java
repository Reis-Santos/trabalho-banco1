package daos;
import java.sql.*;
import modelos.LivroFisicoPOJO;
import ricelabrary.ConexaoBD;

public class LivroFisicoDAO {
	public boolean inserir(LivroFisicoPOJO LF) {
        String sql = "INSERT INTO livro_fisico (cod_livro_fisico, cod_livro, status)"
                   + "VALUES (?, ?, ?)";
        try {
            Connection conn = ConexaoBD.conection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, LF.getCodLivroFisico());
            stmt.setInt(2, LF.getCodLivro());
            stmt.setInt(3, LF.getStatus());
            stmt.executeUpdate();
            System.out.println("Livro Fisico inserido com sucesso!");
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao inserir LIvro Fisico: " + e.getMessage());
            return false;
        }
    }
}
