package modelos;

public class LivroPOJO {

	private static int codLivro;
	private String titulo;
	private String isbn;
	private int ano;
	private int codEditora;
	private int codGenero;

	public LivroPOJO() {
	}

	@SuppressWarnings("static-access")
	public LivroPOJO(int codLivro, String titulo, String isbn, int ano, int codEditora, int codGenero) {
		this.codLivro = codLivro;
		this.titulo = titulo;
		this.isbn = isbn;
		this.ano = ano;
		this.codEditora = codEditora;
		this.codGenero = codGenero;
	}

	// Getters e Setters
	public static int getCodLivro() {
		return codLivro;
	}

	public void setCodLivro(int codLivro) {
		LivroPOJO.codLivro = codLivro;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public int getCodEditora() {
		return codEditora;
	}

	public void setCodEditora(int codEditora) {
		this.codEditora = codEditora;
	}

	public int getCodGenero() {
		return codGenero;
	}

	public void setCodGenero(int codGenero) {
		this.codGenero = codGenero;
	}
}