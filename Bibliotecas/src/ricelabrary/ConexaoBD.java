package ricelabrary;

import java.sql.*;

public class ConexaoBD {
	private static Connection conn;
	public static Connection conection() {
		try {
			Class.forName("org.postgresql.Driver");

			 conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/ricelabrary", "postgres",
					"Urnotalone");
			return conn;
		} catch (Exception e) {
			System.out.println("Banco de dados nao conectado!");
			e.printStackTrace();
			return null; 
		}
	}
}

//Eu odeio você com todas as minhas preces.
//Você me fez perder incontáveis noites de sono.
//Sua existência me irrita.
//Espero que nunca mais dê erros.
//Sua criação do inferno.