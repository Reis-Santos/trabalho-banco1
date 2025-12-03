package daos;

import java.sql.*;
import ricelabrary.ConexaoBD;
import modelos.AutorPOJO;

public class autorDAO {

	public boolean inserir(AutorPOJO autor) {
		String sql = "INSERT INTO autor (cod_autor, nome_autor, nacionalidade) " + "VALUES (?, ?, ?)";
		try {
			Connection conn = ConexaoBD.conection();
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setInt(1, autor.getCodAutor());
			stmt.setString(2, autor.getNomeAutor());
			stmt.setString(3, autor.getNacionalidade());

			stmt.executeUpdate();
			System.out.println("Autor inserido com sucesso!");
			return true;

		} catch (SQLException e) {
			System.out.println("Erro ao inserir Autor: " + e.getMessage());
			return false;
		}
	}

	public void viewAutor(String autorPesquisa) {
		String sql = "SELECT * FROM view_autor_livros WHERE nome_autor ILIKE ?";

		try (Connection conn = ConexaoBD.conection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, "%" + autorPesquisa + "%");
			ResultSet rs = stmt.executeQuery();

			boolean encontrou = false;
			while (rs.next()) {
				encontrou = true;

				String nome = rs.getString("nome_autor");
				String nacionalidade = rs.getString("nacionalidade");
				String livros = rs.getString("livros");

				System.out.println("---------------------------------");
				System.out.println("Nome: " + nome);
				System.out.println("Nacionalidade: " + nacionalidade);
				System.out.println("Livros: " + livros);
			}

			if (!encontrou) {
				System.out.println("Nenhum autor encontrado com esse nome.");
			}

		} catch (SQLException e) {
			System.out.println("Erro ao pesquisar autores: " + e.getMessage());
		}
	}
	
	public boolean deletarAutor(int codAutor) {
	    String sql = "CALL deletar_autor(?);";

	    try (Connection conn = ConexaoBD.conection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.setInt(1, codAutor);
	        stmt.execute();

	        System.out.println("Procedure 'deletar_autor' executada.");
	        return true;

	    } catch (SQLException e) {
	        System.out.println("Erro ao deletar autor: " + e.getMessage());
	        return false;
	    }
	}
}
