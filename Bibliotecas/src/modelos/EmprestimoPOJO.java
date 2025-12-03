package modelos;

import java.time.LocalDate;

public class EmprestimoPOJO {
	private int codEmprestimo;
	private int codUsuario;
	private int codLivroFisico;
	private LocalDate dataEmprestimo;
	private LocalDate dataPrevistaDevolucao;
	private LocalDate dataDevolucao;
	private int multa;

	public EmprestimoPOJO() {
	}

	public EmprestimoPOJO(int codEmprestimo, int codUsuario, int codLivroFisico, LocalDate dataEmprestimo,
			LocalDate dataPrevistaDevolucao, LocalDate dataDevolucao, int multa) {
		this.codEmprestimo = codEmprestimo;
		this.codUsuario = codUsuario;
		this.codLivroFisico = codLivroFisico;
		this.dataEmprestimo = dataEmprestimo;
		this.dataPrevistaDevolucao = dataPrevistaDevolucao;
		this.dataDevolucao = dataDevolucao;
		this.multa = multa;
	}

	public int getCodEmprestimo() {
		return codEmprestimo;
	}

	public void setCodEmprestimo(int codEmprestimo) {
		this.codEmprestimo = codEmprestimo;
	}

	public int getCodUsuario() {
		return codUsuario;
	}

	public void setCodUsuario(int codUsuario) {
		this.codUsuario = codUsuario;
	}

	public int getCodLivroFisico() {
		return codLivroFisico;
	}

	public void setCodLivroFisico(int codLivroFisico) {
		this.codLivroFisico = codLivroFisico;
	}

	public LocalDate getDataEmprestimo() {
		return dataEmprestimo;
	}

	public void setDataEmprestimo(LocalDate dataEmprestimo) {
		this.dataEmprestimo = dataEmprestimo;
	}

	public LocalDate getDataPrevistaDevolucao() {
		return dataPrevistaDevolucao;
	}

	public void setDataPrevistaDevolucao(LocalDate dataPrevistaDevolucao) {
		this.dataPrevistaDevolucao = dataPrevistaDevolucao;
	}

	public LocalDate getDataDevolucao() {
		return dataDevolucao;
	}

	public void setDataDevolucao(LocalDate dataDevolucao) {
		this.dataDevolucao = dataDevolucao;
	}

	public int getMulta() {
		return multa;
	}

	public void setMulta(int multa) {
		this.multa = multa;
	}
}
