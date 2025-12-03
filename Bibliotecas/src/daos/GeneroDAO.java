package daos;
import java.sql.*;
import ricelabrary.ConexaoBD;
import modelos.GeneroPOJO;
public class GeneroDAO {
	 public boolean inserir(GeneroPOJO genero) {
	        String sql = "INSERT INTO genero (cod_genero, nome_genero)"
	                   + "VALUES (?, ?)";
	        try {
	            Connection conn = ConexaoBD.conection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	            stmt.setInt(1, genero.getCodGenero());
	            stmt.setString(2, genero.getNomeGenero());
	         
	            stmt.executeUpdate();
	            System.out.println("genero inserido com sucesso!");
	            return true;

	        } catch (SQLException e) {
	            System.out.println("Erro ao inserir Genero: " + e.getMessage());
	            return false;
	        }
	    }
}
