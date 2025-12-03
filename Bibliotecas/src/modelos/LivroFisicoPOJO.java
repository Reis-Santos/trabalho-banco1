package modelos;

public class LivroFisicoPOJO {
	private int codLivroFisico;
	private int codLivro;
	private int status;
	
    public LivroFisicoPOJO() {
    }

    public LivroFisicoPOJO(int codLivroFisico, int codLivro, int status) {
        this.codLivroFisico = codLivroFisico;
        this.codLivro = codLivro;
        this.status = status;
    }

    public int getCodLivroFisico() {
        return codLivroFisico;
    }

    public void setCodLivroFisico(int codLivroFisico) {
        this.codLivroFisico = codLivroFisico;
    }

    public int getCodLivro() {
        return codLivro;
    }

    public void setCodLivro(int codLivro) {
        this.codLivro = codLivro;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
