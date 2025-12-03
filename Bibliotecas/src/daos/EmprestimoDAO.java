package daos;

import modelos.EmprestimoPOJO;
import ricelabrary.ConexaoBD;
import java.sql.*;
import java.time.LocalDate;
public class EmprestimoDAO {
	
	public boolean inserir(EmprestimoPOJO emprestimo) {
		String sql = "INSERT INTO emprestimo (cod_emprestimo, cod_usuario, id_livro_fisico, "
				+ "data_emprestimo, data_prevista_devolucao, data_devolucao, multa) " + "VALUES (?, ?, ?, ?, ?, ?, ?)";
		try {
			Connection conn = ConexaoBD.conection();
			PreparedStatement stmt = conn.prepareStatement(sql);

			stmt.setInt(1, emprestimo.getCodEmprestimo());
			stmt.setInt(2, emprestimo.getCodUsuario());
			stmt.setInt(3, emprestimo.getCodLivroFisico());

			if (emprestimo.getDataEmprestimo() != null)
				stmt.setDate(4, java.sql.Date.valueOf(emprestimo.getDataEmprestimo()));
			else
				stmt.setDate(4, null);

			if (emprestimo.getDataPrevistaDevolucao() != null)
				stmt.setDate(5, java.sql.Date.valueOf(emprestimo.getDataPrevistaDevolucao()));
			else
				stmt.setDate(5, null);

			if (emprestimo.getDataDevolucao() != null)
				stmt.setDate(6, java.sql.Date.valueOf(emprestimo.getDataDevolucao()));
			else
				stmt.setDate(6, null);

			stmt.setInt(7, emprestimo.getMulta());

			stmt.executeUpdate();
			System.out.println("Empréstimo inserido com sucesso!");
			return true;

		} catch (SQLException e) {
			System.out.println("Erro ao inserir empréstimo: " + e.getMessage());
			return false;
		}
	}
	
	public boolean registrarEmprestimo(int codUsuario, int codLivro) {
	    String sqlSelecionarFisico = "SELECT cod_livro_fisico FROM livro_fisico " +
	                                 "WHERE cod_livro = ? AND status = 1 LIMIT 1"; // 1 = DISPONIVEL
	    String sqlInserirEmprestimo = "INSERT INTO emprestimo " +
	                                  "(cod_usuario, cod_livro_fisico, data_emprestimo, data_prevista_devolucao) " +
	                                  "VALUES (?, ?, ?, ?)";
	    String sqlAtualizarFisico = "UPDATE livro_fisico SET status = 2 WHERE cod_livro_fisico = ?"; // 2 = EMPRESTADO

	    try (Connection conn = ConexaoBD.conection()) {

	        // 1. Seleciona um livro físico disponível
	        PreparedStatement stmtSelect = conn.prepareStatement(sqlSelecionarFisico);
	        stmtSelect.setInt(1, codLivro);
	        ResultSet result = stmtSelect.executeQuery();

	        if (result.next()) {
	            int codFisico = result.getInt("cod_livro_fisico");

	            // 2. Inserir empréstimo com datas
	            PreparedStatement stmtInsert = conn.prepareStatement(sqlInserirEmprestimo);
	            stmtInsert.setInt(1, codUsuario);
	            stmtInsert.setInt(2, codFisico);

	           Date hoje = Date.valueOf(LocalDate.now());
	           Date dataPrevista = Date.valueOf(LocalDate.now().plusDays(10));

	            stmtInsert.setDate(3, hoje);
	            stmtInsert.setDate(4, dataPrevista);

	            stmtInsert.executeUpdate();

	            // 3. Atualizar status do livro físico para EMPRESTADO
	            PreparedStatement stmtUpdate = conn.prepareStatement(sqlAtualizarFisico);
	            stmtUpdate.setInt(1, codFisico);
	            stmtUpdate.executeUpdate();

	            return true; // empréstimo realizado
	        } else {
	            return false; // nenhum livro físico disponível
	        }

	    } catch (SQLException e) {
	        System.out.println("Erro ao realizar empréstimo: " + e.getMessage());
	        return false;
	    }
	}
	
	public void pesquisarEmprestimos(String nomeUsuario) {
	    String sql = "SELECT * FROM view_emprestimos WHERE nome_usuario ILIKE ? ORDER BY data_emprestimo DESC";

	    try (Connection conn = ConexaoBD.conection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.setString(1, "%" + nomeUsuario + "%");
	        ResultSet rs = stmt.executeQuery();

	        boolean encontrou = false;
	        while (rs.next()) {
	            encontrou = true;

	            int codEmprestimo = rs.getInt("cod_emprestimo");
	            String usuario = rs.getString("nome_usuario");
	            String livro = rs.getString("livro");
	            java.sql.Date dataEmprestimo = rs.getDate("data_emprestimo");
	            java.sql.Date dataPrevista = rs.getDate("data_prevista_devolucao");
	            java.sql.Date dataDevolucao = rs.getDate("data_devolucao");
	            int multa = rs.getInt("multa");

	            System.out.println("---------------------------------");
	            System.out.println("Código Empréstimo: " + codEmprestimo);
	            System.out.println("Usuário: " + usuario);
	            System.out.println("Livro: " + livro);
	            System.out.println("Data Empréstimo: " + dataEmprestimo);
	            System.out.println("Data Prevista Devolução: " + dataPrevista);
	            System.out.println("Data Devolução: " + dataDevolucao);
	            System.out.println("Multa: " + multa);
	        }

	        if (!encontrou) {
	            System.out.println("Nenhum empréstimo encontrado para este usuário.");
	        }

	    } catch (SQLException e) {
	        System.out.println("Erro ao pesquisar empréstimos: " + e.getMessage());
	    }
	}
	
	public boolean deletarEmprestio(int codEmprestio) {
	    String sql = "{ CALL deletar_emprestimo(?) }"; // Chama a procedure no banco

	    try (Connection conn = ConexaoBD.conection();
	         CallableStatement stmt = conn.prepareCall(sql)) {

	        stmt.setInt(1, codEmprestio); // Passa o parâmetro
	        stmt.execute();           // Executa a procedure
	        System.out.println("Procedure de deletar Emprestimo executada com sucesso.");
	        return true;

	    } catch (SQLException e) {
	        System.out.println("Erro ao deletar Emprestimo: " + e.getMessage());
	        return false;
	    }
	}
}
