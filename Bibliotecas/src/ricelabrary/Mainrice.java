package ricelabrary;

import java.util.Scanner;
import daos.*;
import modelos.*;

public class Mainrice {
	// DAO MANENGER
	static DaoManenger DM = new DaoManenger();
	// POJO USUARIO
	static UsuarioPOJO Usuario = new UsuarioPOJO();

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		// comeca a conexao e tela de login
		ConexaoBD.conection();

		boolean acesso = Menus.telaLogin(scan, Usuario);
		// os menus apos login
		if (acesso && DaoManenger.codigoTipo == 2) {
			Menus.TelaAcoes(scan);
		} else if (acesso && DaoManenger.codigoTipo == 1) {
			Menus.menuFuncionario(scan);
		}

		scan.close();
	}
}
