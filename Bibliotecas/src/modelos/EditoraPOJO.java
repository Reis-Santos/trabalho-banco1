package modelos;

public class EditoraPOJO {
	private int codEditora;
	private String nomeEditora;
	private int cnpj;
	private int telefone;
	private String emailEditora;
	private int cep;
	private String site;

	public EditoraPOJO() {
	}

	public EditoraPOJO(int codEditora, String nomeEditora, int cnpj, int telefone, String emailEditora, int cep,
			String site) {
		this.codEditora = codEditora;
		this.nomeEditora = nomeEditora;
		this.cnpj = cnpj;
		this.telefone = telefone;
		this.emailEditora = emailEditora;
		this.cep = cep;
		this.site = site;
	}

	public int getCodEditora() {
		return codEditora;
	}

	public void setCodEditora(int codEditora) {
		this.codEditora = codEditora;
	}

	public String getNomeEditora() {
		return nomeEditora;
	}

	public void setNomeEditora(String nomeEditora) {
		this.nomeEditora = nomeEditora;
	}

	public int getCnpj() {
		return cnpj;
	}

	public void setCnpj(int cnpj) {
		this.cnpj = cnpj;
	}

	public int getTelefone() {
		return telefone;
	}

	public void setTelefone(int telefone) {
		this.telefone = telefone;
	}

	public String getEmailEditora() {
		return emailEditora;
	}

	public void setEmailEditora(String emailEditora) {
		this.emailEditora = emailEditora;
	}

	public int getCep() {
		return cep;
	}

	public void setCep(int cep) {
		this.cep = cep;
	}

	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}
}
