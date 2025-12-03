package daos;

import java.sql.*;
import java.util.Scanner;

import ricelabrary.ConexaoBD;
import modelos.LivroPOJO;
import modelos.UsuarioPOJO;

public class LivroDAO {

	@SuppressWarnings("static-access")
	public boolean inserir(LivroPOJO livro) {
		String sql = "INSERT INTO livro (cod_livro, titulo, isbn, ano, cod_editora, cod_genero) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";

		try {
			Connection conn = ConexaoBD.conection();
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setInt(1, livro.getCodLivro());
			stmt.setString(2, livro.getTitulo());
			stmt.setString(3, livro.getIsbn());
			stmt.setInt(4, livro.getAno());
			stmt.setInt(5, livro.getCodEditora());
			stmt.setInt(6, livro.getCodGenero());

			stmt.executeUpdate();
			System.out.println("Livro inserido com sucesso!");
			return true;

		} catch (SQLException e) {
			System.out.println("Erro ao inserir livro: " + e.getMessage());
			return false;
		}
	}

	public static void viewLivro(String tituloPesquisa, Scanner scan) {
		try (Connection conn = ConexaoBD.conection();

				PreparedStatement stmt = conn
						.prepareStatement("SELECT * FROM view_livros_comp WHERE titulo_livro LIKE ?")) {
			boolean achou = false;
			stmt.setString(1, "%" + tituloPesquisa + "%");
			ResultSet result = stmt.executeQuery();

			while (result.next()) {
				achou = true;
				System.out.println("------------------------------------");
				System.out.println("Título: " + result.getString("titulo_livro"));
				System.out.println("Autores: " + result.getString("nomes_autores"));
				System.out.println("Editora: " + result.getString("nome_editora"));
				System.out.println("Gênero: " + result.getString("nome_genero"));
				System.out.println("Ano: " + result.getInt("ano_lancamento"));
				System.out.println("Quantidade de exemplares: " + result.getInt("qtd_fisicos"));
				System.out.println("------------------------------------");

			}
			int qtdFisicos = result.getInt("qtd_fisicos");

			if (qtdFisicos > 0) {
				System.out.print("Deseja pegar este livro emprestado? (s/n): ");
				String resposta = scan.nextLine().toLowerCase();
				if (resposta.equals("s")) {
					DaoManenger.EmprestimoDAO.registrarEmprestimo(UsuarioPOJO.getCodUsuario(), LivroPOJO.getCodLivro());
					System.out.println("Empréstimo registrado com sucesso!");
				}
			} else {
				System.out.println("Não há exemplares disponíveis para empréstimo.");
			}

			if (!achou) {
				System.out.println("Nenhum livro encontrado com esse título.");
			}

		} catch (SQLException e) {
			System.out.println("Erro ao pesquisar livros: " + e.getMessage());
		}
	}
	public boolean deletarLivro(int codLivro) {
	    String sql = "CALL deletar_livro(?);";

	    try (Connection conn = ConexaoBD.conection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.setInt(1, codLivro);
	        stmt.execute();

	        System.out.println("Procedure 'deletar_livro' executada.");
	        return true;

	    } catch (SQLException e) {
	        System.out.println("Erro ao deletar livro: " + e.getMessage());
	        return false;
	    }
	}
}
