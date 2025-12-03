package daos;

import modelos.EditoraPOJO;
import ricelabrary.ConexaoBD;
import java.sql.*;

public class EditoraDAO {
	public boolean inserir(EditoraPOJO editora) {
		String sql = "INSERT INTO editora (cod_editora, nome_editora, cnpj, telefone_editora, email_editora, cep, site) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?)";
		try {
			Connection conn = ConexaoBD.conection();
			PreparedStatement stmt = conn.prepareStatement(sql);

			stmt.setInt(1, editora.getCodEditora());
			stmt.setString(2, editora.getNomeEditora());
			stmt.setInt(3, editora.getCnpj());
			stmt.setInt(4, editora.getTelefone());
			stmt.setString(5, editora.getEmailEditora());
			stmt.setInt(6, editora.getCep());
			stmt.setString(7, editora.getSite());

			stmt.executeUpdate();
			System.out.println("Editora inserida com sucesso!");
			return true;

		} catch (SQLException e) {
			System.out.println("Erro ao inserir Editora: " + e.getMessage());
			return false;
		}
	}

	public void viewEditora(String nomeParcial) {
		String sql = "SELECT * FROM editora WHERE nome_editora ILIKE ?"; // ILIKE = case-insensitive no Postgres

		try (Connection conn = ConexaoBD.conection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, "%" + nomeParcial + "%");
			ResultSet result = stmt.executeQuery();

			boolean encontrou = false;
			while (result.next()) {
				encontrou = true;

				String nome = result.getString("nome_editora");
				int cnpj = result.getInt("cnpj");
				int telefone = result.getInt("telefone_editora");
				String email = result.getString("email_editora");
				int cep = result.getInt("cep");
				String site = result.getString("site");

				System.out.println("---------------------------------");
				System.out.println("Nome: " + nome);
				System.out.println("CNPJ: " + cnpj);
				System.out.println("Telefone: " + telefone);
				System.out.println("Email: " + email);
				System.out.println("CEP: " + cep);
				System.out.println("Site: " + site);
			}

			if (!encontrou) {
				System.out.println("Nenhuma editora encontrada com esse nome.");
			}

		} catch (SQLException e) {
			System.out.println("Erro ao pesquisar editoras: " + e.getMessage());
		}
	}
	public boolean deletarEditora(int codEditora) {
	    String sql = "CALL deletar_editora(?);";

	    try (Connection conn = ConexaoBD.conection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.setInt(1, codEditora);
	        stmt.execute();

	        System.out.println("Procedure 'deletar_editora' executada.");
	        return true;

	    } catch (SQLException e) {
	        System.out.println("Erro ao deletar editora: " + e.getMessage());
	        return false;
	    }
	}
}
