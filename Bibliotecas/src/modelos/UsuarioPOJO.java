package modelos;

public class UsuarioPOJO {

	private static int codUsuario;
	private String nomeUsuario;
	private int senhaUsuario;
	private int cpfUsuario;
	private int telefoneUsuario;
	private String emailUsuario;
	private int cepUsuario;
	private int tipoUsuario;

	public UsuarioPOJO() {
	}

	@SuppressWarnings("static-access")
	public UsuarioPOJO(int codUsuario, String nomeUsuario, int senhaUsuario, int cpfUsuario, int telefoneUsuario,
			String emailUsuario, int cepUsuario, int tipoUsuario) {
		this.codUsuario = codUsuario;
		this.nomeUsuario = nomeUsuario;
		this.senhaUsuario = senhaUsuario;
		this.cpfUsuario = cpfUsuario;
		this.telefoneUsuario = telefoneUsuario;
		this.emailUsuario = emailUsuario;
		this.cepUsuario = cepUsuario;
		this.tipoUsuario = tipoUsuario;
	}

	public static int getCodUsuario() {
		return codUsuario;
	}

	@SuppressWarnings("static-access")
	public void setCodUsuario(int codUsuario) {
		this.codUsuario = codUsuario;
	}

	public String getNomeUsuario() {
		return nomeUsuario;
	}

	public void setNomeUsuario(String nomeUsuario) {
		this.nomeUsuario = nomeUsuario;
	}

	public int getSenhaUsuario() {
		return senhaUsuario;
	}

	public void setSenhaUsuario(int senhaUsuario) {
		this.senhaUsuario = senhaUsuario;
	}

	public int getCpfUsuario() {
		return cpfUsuario;
	}

	public void setCpfUsuario(int cpfUsuario) {
		this.cpfUsuario = cpfUsuario;
	}

	public int getTelefoneUsuario() {
		return telefoneUsuario;
	}

	public void setTelefoneUsuario(int telefoneUsuario) {
		this.telefoneUsuario = telefoneUsuario;
	}

	public String getEmailUsuario() {
		return emailUsuario;
	}

	public void setEmailUsuario(String emailUsuario) {
		this.emailUsuario = emailUsuario;
	}

	public int getCepUsuario() {
		return cepUsuario;
	}

	public void setCepUsuario(int cepUsuario) {
		this.cepUsuario = cepUsuario;
	}

	public int getTipoUsuario() {
		return tipoUsuario;
	}

	public void setTipoUsuario(int tipoUsuario) {
		this.tipoUsuario = tipoUsuario;
	}
}
