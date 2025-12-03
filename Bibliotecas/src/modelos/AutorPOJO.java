package modelos;

public class AutorPOJO {
	private int codAutor;
	private String nomeAutor;
	private String nacionalidade;

	public AutorPOJO() {
	}

	public AutorPOJO(int codAutor, String nomeAutor, String nacionalidade) {
		this.codAutor = codAutor;
		this.nomeAutor = nomeAutor;
		this.nacionalidade = nacionalidade;
	}

	public int getCodAutor() {
		return codAutor;
	}

	public void setCodAutor(int codAutor) {
		this.codAutor = codAutor;
	}

	public String getNomeAutor() {
		return nomeAutor;
	}

	public void setNomeAutor(String nomeAutor) {
		this.nomeAutor = nomeAutor;
	}

	public String getNacionalidade() {
		return nacionalidade;
	}

	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}
}
