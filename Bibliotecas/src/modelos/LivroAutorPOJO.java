package modelos;

public class LivroAutorPOJO {

	private int codLivro;
	private int codAutor;

	public LivroAutorPOJO() {
	}

	public LivroAutorPOJO(int codLivro, int codAutor) {
		this.codLivro = codLivro;
		this.codAutor = codAutor;
	}

	public int getCodLivro() {
		return codLivro;
	}

	public int getCodAutor() {
		return codAutor;
	}

	public void setCodLivro(int codLivro) {
		this.codLivro = codLivro;
	}

	public void setCodAutor(int codAutor) {
		this.codAutor = codAutor;
	}
}
