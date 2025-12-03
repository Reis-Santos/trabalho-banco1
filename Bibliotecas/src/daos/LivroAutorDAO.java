package daos;

import java.sql.*;
import modelos.LivroAutorPOJO;
import ricelabrary.ConexaoBD;

public class LivroAutorDAO {
	public boolean inserir(LivroAutorPOJO la) {
        String sql = "INSERT INTO  livro_autor (cod_livro, cod_autor) "
                   + "VALUES (?, ?)";
        try {
            Connection conn = ConexaoBD.conection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1,la.getCodLivro());
            stmt.setInt(2,la.getCodAutor());
            stmt.executeUpdate();
            System.out.println("relacao inserida com sucesso!");
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao inserir relacao: " + e.getMessage());
            return false;
        }
    }
}
