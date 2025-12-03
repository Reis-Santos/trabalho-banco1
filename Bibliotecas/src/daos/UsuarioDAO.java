package daos;

import java.sql.*;
import ricelabrary.ConexaoBD;
import modelos.TipoUsuario;
import modelos.UsuarioPOJO;

public class UsuarioDAO {
   
	@SuppressWarnings("static-access")
	public boolean inserir(UsuarioPOJO usuario) {
		String sql = "INSERT INTO usuario (cod_usuario, nome_usuario, senha, cpf, telefone_usuario, email, cep, tipo_usuario)"
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		try {
			Connection conn = ConexaoBD.conection();
			PreparedStatement stmt = conn.prepareStatement(sql);

			stmt.setInt(1, usuario.getCodUsuario());
			stmt.setString(2, usuario.getNomeUsuario());
			stmt.setInt(3, usuario.getSenhaUsuario());
			stmt.setInt(4, usuario.getCpfUsuario());
			stmt.setInt(5, usuario.getTelefoneUsuario());
			stmt.setString(6, usuario.getEmailUsuario());
			stmt.setInt(7, usuario.getCepUsuario());
			stmt.setInt(8, usuario.getTipoUsuario());

			stmt.executeUpdate();
			System.out.println("Usuario inserido com sucesso!");
			return true;

		} catch (SQLException e) {
			System.out.println("Erro ao inserir usuário: " + e.getMessage());
			return false;
		}
	}

	public boolean autenticar(UsuarioPOJO usuario) {
		String sql = "SELECT tipo_usuario, nome_usuario FROM usuario WHERE email = ? AND senha = ?";

		try (Connection conn = ConexaoBD.conection();
			PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, usuario.getEmailUsuario());
			stmt.setInt(2, usuario.getSenhaUsuario());

			ResultSet result = stmt.executeQuery();

			if (result.next()) {
			 DaoManenger.codigoTipo = result.getInt("tipo_usuario");
				usuario.setNomeUsuario(result.getString("nome_usuario"));
				int codigoTipo = DaoManenger.codigoTipo;
				TipoUsuario tipo = TipoUsuario.statusShow(codigoTipo);

				if (tipo != null)
					usuario.setTipoUsuario(codigoTipo);

				return true; // se o login for correto
			} else {
				return false; // algo foi escrito errado
			}

		} catch (SQLException e) {
			System.out.println("Erro ao autenticar usuário: " + e.getMessage());
			return false;
		}
	}
}
