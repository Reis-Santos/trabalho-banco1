package modelos;

public enum TipoUsuario {
	FUNCIONARIO(1), COMUM(2);

	private final int codigoTipo;

	TipoUsuario(int codigoTipo) {
		this.codigoTipo = codigoTipo;
	}

	public int getcodigoTipo() {
		return codigoTipo;
	}

	public static TipoUsuario statusShow(int codigoTipo) {
		for (TipoUsuario status : TipoUsuario.values()) {
			if (status.getcodigoTipo() == codigoTipo) {
				return status;
			}
		}
		return null;
	}
}
