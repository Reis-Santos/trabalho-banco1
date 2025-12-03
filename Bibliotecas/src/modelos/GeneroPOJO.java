package modelos;

public class GeneroPOJO {
	private int codGenero;
	private String nomeGenero;

	public GeneroPOJO() {
	}

	public GeneroPOJO(int codGenero, String nomeGenero) {
		this.codGenero = codGenero;
		this.nomeGenero = nomeGenero;
	}
	public int getCodGenero() {
		return codGenero;
	}

	public void setCodGenero(int codGenero) {
		this.codGenero = codGenero;
	}
	
	public String getNomeGenero() {
		return nomeGenero;
	}

	public void setNomeGenero(String nomeGenero) {
		this.nomeGenero = nomeGenero;
	}

}
