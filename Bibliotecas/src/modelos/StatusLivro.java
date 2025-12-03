package modelos;

public enum StatusLivro {
	DISPONIVEL(1), EMPRESTADO(2), RESERVADO(3), DANIFICADO(4);

	private final int codigo;

	StatusLivro(int codigo) {
		this.codigo = codigo;
	}

	public int getCodigo() {
		return codigo;
	}

	public static StatusLivro statusShow(int codigo) {
		for (StatusLivro status : StatusLivro.values()) {
			if (status.getCodigo() == codigo) {
				return status;
			}
		}
		return null;
	}
}
