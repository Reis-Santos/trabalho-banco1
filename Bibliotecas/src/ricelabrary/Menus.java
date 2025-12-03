package ricelabrary;

import java.util.Scanner;
import daos.DaoManenger;
import modelos.*;

public class Menus {

	static LivroPOJO livro = new LivroPOJO();
	static AutorPOJO autor = new AutorPOJO();
	static GeneroPOJO genero = new GeneroPOJO();
	static UsuarioPOJO Usuario = new UsuarioPOJO();
	static LivroAutorPOJO La = new LivroAutorPOJO();
	static LivroFisicoPOJO Lf = new LivroFisicoPOJO();
	static EditoraPOJO editora = new EditoraPOJO();
	static EmprestimoPOJO emprestimo = new EmprestimoPOJO();

	// uns fru fru pro programa
	public static void timer(int segundos) {
		try {
			Thread.sleep(segundos * 1000); // converte segundos em milissegundos
		} catch (InterruptedException e) {
			System.out.println("A espera foi interrompida.");
			Thread.currentThread().interrupt(); // mantem como tava antes
		}
	}

	public static void limpaTela() {
		for (int i = 0; i < 200; i++) {
			System.out.println();
		}
	}

	// oque realmente vai ser visto

	public static void exibirNome() {
		System.out.println(
				"   ___      _                               _              _                                _  _  ");
		System.out.println(
				"  | _ \\    (_)     __      ___      o O O  | |     __ _   | |__      _ _   __ _      _ _   | || | ");
		System.out.println(
				"  |   /    | |    / _|    / -_)    o       | |__  / _` |  | '_ \\    | '_| / _` |    | '_|   \\_, | ");
		System.out.println(
				"  |_|_\\   _|_|_   \\__|_   \\___|   TS__[O]  |____| \\__,_|  |_.__/   _|_|_  \\__,_|   _|_|_   _|__/  ");
		System.out.println(
				"_|\"\"\"\"\"|_|\"\"\"\"\"|_|\"\"\"\"\"|_|\"\"\"\"\"| {======|_|\"\"\"\"\"|_|\"\"\"\"\"|_|\"\"\"\"\"|_|\"\"\"\"\"|_|\"\"\"\"\"|_|\"\"\"\"\"|_| \"\"\"\"| ");
		System.out.println(
				"`\"-0-0-'`\"-0-0-'`\"-0-0-'`\"-0-0-'./o--000'`\"-0-0-'`\"-0-0-'`\"-0-0-'`\"-0-0-'`\"-0-0-'`\"-0-0-'`\"-0-0-'`\"-0-0-'");
	}

	public static boolean telaLogin(Scanner scan, UsuarioPOJO usuario) {
		boolean acesso;
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		do {
			System.out.println("##=====## TELA DE LOGIN ##=====##");
			System.out.println(" ");
			System.out.println("Por favor digite seu:");
			System.out.println(" ");
			System.out.print("Email: ");
			String email = scan.nextLine();
			System.out.println(" ");
			System.out.print("Senha (número): ");
			int senha = scan.nextInt();
			scan.nextLine();
			usuario.setEmailUsuario(email);
			usuario.setSenhaUsuario(senha);

			acesso = DaoManenger.UsuarioDAO.autenticar(usuario);

			if (acesso) {
				System.out.println(" ");
				System.out.println("Login efetuado com sucesso! Bem vindo " + usuario.getNomeUsuario());
			} else {
				System.out.println(" ");
				System.out.println("Email ou senha incorretos.");
			}
		} while (acesso != true);
		return acesso;
	}

	public static void TelaAcoes(Scanner scan) {
		int opcao = 0;
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		do {
			System.out.println(" ");
			System.out.println("##=====## MENU DE AÇÕES ##=====##");
			System.out.println("1 - Pesquisar livro");
			System.out.println("2 - Pesquisar editora");
			System.out.println("3 - Pesquisar autor");
			System.out.println("3 - Meus emprestimos");
			System.out.println("0 - Sair");
			System.out.print("Escolha uma opção: ");
			opcao = scan.nextInt();
			switch (opcao) {
			case 1:
				telaPesquisaLivro(scan); // método de pesquisa de livro
				break;
			case 2:
				telaPesquisaEditora(scan); // método de pesquisa de editora
				break;
			case 3:
				telaPesquisaAutor(scan); // método de pesquisa de autor
				break;
			case 4:
				telaPesquisaEmprestimo(scan);// método de pesquisa de emprestimo
				break;
			case 0:
				System.out.println("Saindo...");
				break;
			default:
				System.out.println("Opção inválida! Tente novamente.");
			}

		} while (opcao != 4);
	}

	public static void menuFuncionario(Scanner scan) {
		int opcao;
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		do {
			System.out.println("##=====## MENU FUNCIONÁRIO ##=====##");
			System.out.println("1 - Inserções");
			System.out.println("2 - Atualizações");
			System.out.println("3 - Exclusões");
			System.out.println("4 - Consultas");
			System.out.println("0 - Sair");
			System.out.print("Escolha uma opção: ");
			opcao = Integer.parseInt(scan.nextLine());

			switch (opcao) {
			case 1 -> menuInsercoes(scan);
			case 2 -> menuAtualizacoes(scan);
			case 3 -> menuExclusoes(scan);
			case 4 -> menuConsultas(scan);
			case 0 -> System.out.println("Saindo do menu do funcionário...");
			default -> System.out.println("Opção inválida, tente novamente!");
			}
		} while (opcao != 0);
	}

	private static void menuInsercoes(Scanner scan) {
		int opcao;
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		do {
			System.out.println("##=====## INSERIR ##=====##");
			System.out.println("1 - Novo livro");
			System.out.println("2 - Novo autor");
			System.out.println("3 - Nova editora");
			System.out.println("4 - Novo usuário");
			System.out.println("0 - Voltar");
			System.out.print("Escolha uma opção: ");
			opcao = Integer.parseInt(scan.nextLine());

			switch (opcao) {
			case 1 -> inserirLivro(scan);
			case 2 -> inserirAutor(scan);
			case 3 -> inserirEditora(scan);
			case 4 -> inserirUsuario(scan);
			case 0 -> menuFuncionario(scan);
			default -> System.out.println("Opção inválida!");
			}
		} while (opcao != 0);
	}

	private static void menuAtualizacoes(Scanner scan) {
		int opcao;
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		do {
			System.out.println("\n===== ATUALIZAR =====");
			System.out.println("1 - Livro");
			System.out.println("2 - Autor");
			System.out.println("3 - Editora");
			System.out.println("4 - Usuário");
			System.out.println("0 - Voltar");
			System.out.print("Escolha uma opção: ");
			opcao = Integer.parseInt(scan.nextLine());

			switch (opcao) {
			case 1 -> System.out.println("Chamaria o método de atualizar livro");
			case 2 -> System.out.println("Chamaria o método de atualizar autor");
			case 3 -> System.out.println("Chamaria o método de atualizar editora");
			case 4 -> System.out.println("Chamaria o método de atualizar usuário");
			case 0 -> menuFuncionario(scan);
			default -> System.out.println("Opção inválida!");
			}
		} while (opcao != 0);
	}

	private static void menuExclusoes(Scanner scan) {
		int opcao;
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		do {
			System.out.println("##=====## EXCLUIR ##=====##");
			System.out.println("1 - Livro");
			System.out.println("2 - Autor");
			System.out.println("3 - Editora");
			System.out.println("4 - Emprestimo");
			System.out.println("0 - Voltar");
			System.out.print("Escolha uma opção: ");
			opcao = Integer.parseInt(scan.nextLine());

			switch (opcao) {
			case 1 -> System.out.println("Chamaria o método de excluir livro");
			case 2 -> System.out.println("Chamaria o método de excluir autor");
			case 3 -> System.out.println("Chamaria o método de excluir editora");
			case 4 -> deletarEmprestimo(scan);
			case 0 -> menuFuncionario(scan);
			default -> System.out.println("Opção inválida!");
			}
		} while (opcao != 0);
	}

	private static void menuConsultas(Scanner scan) {
		int opcao;
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		do {
			System.out.println("##=====## CONSULTAS ##=====##");
			System.out.println("1 - Livros");
			System.out.println("2 - Autores");
			System.out.println("3 - Editoras");
			System.out.println("4 - Empréstimos");
			System.out.println("0 - Voltar");
			System.out.print("Escolha uma opção: ");
			opcao = Integer.parseInt(scan.nextLine());

			switch (opcao) {
			case 1 -> telaPesquisaLivro(scan);
			case 2 -> telaPesquisaAutor(scan);
			case 3 -> telaPesquisaEditora(scan);
			case 4 -> telaPesquisaEmprestimo(scan);
			case 0 -> menuFuncionario(scan);
			default -> System.out.println("Opção inválida!");
			}
		} while (opcao != 0);
	}

	@SuppressWarnings("static-access")
	public static void telaPesquisaLivro(Scanner scan) {
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		System.out.println("##=====## PESQUISA DE LIVROS ##=====##");
		System.out.print("Digite título do livro: ");
		scan.nextLine();
		String tituloPesquisa = scan.nextLine();
		DaoManenger.LivroDAO.viewLivro(tituloPesquisa, scan);
	}

	public static void telaPesquisaEditora(Scanner scan) {
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		System.out.println("##=====## PESQUISA DE EDITORAS ##=====##");
		System.out.print("Digite nome da editora:");
		scan.nextLine();
		String nomePesquisa = scan.nextLine();
		DaoManenger.EditoraDAO.viewEditora(nomePesquisa);
	}

	public static void telaPesquisaAutor(Scanner scan) {
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		System.out.println("##=====## PESQUISA DE LIVROS ##=====##");
		System.out.print("Digite título do livro: ");
		String autorPesquisa = scan.nextLine();
		scan.nextLine();
		DaoManenger.AutorDAO.viewAutor(autorPesquisa);
	}

	public static void telaPesquisaEmprestimo(Scanner scan) {
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		System.out.println("##=====## PESQUISA DE EMPRESTIMOS ##=====##");
		System.out.print("Digite o nome do Usuario: ");
		scan.nextLine();
		String emprestimoPesquisa = scan.nextLine();
		DaoManenger.EmprestimoDAO.pesquisarEmprestimos(emprestimoPesquisa);
	}

	private static void inserirAutor(Scanner scan) {
		timer(3);
		System.out.println(" ");
		System.out.print("Código do Autor: ");
		int codAutor = Integer.parseInt(scan.nextLine());

		System.out.print("Nome do Autor: ");
		String nomeAutor = scan.nextLine();

		System.out.print("Nacionalidade: ");
		String nacionalidade = scan.nextLine();

		AutorPOJO autor = new AutorPOJO(codAutor, nomeAutor, nacionalidade);

		if (DaoManenger.AutorDAO.inserir(autor)) {
			System.out.println("Autor inserido com sucesso!");
		} else {
			System.out.println("Falha ao inserir autor.");
		}
	}

	private static void inserirLivro(Scanner scan) {
		timer(3);
		System.out.println(" ");
		System.out.print("Código do Livro: ");
		int codLivro = Integer.parseInt(scan.nextLine());

		System.out.print("Título: ");
		String titulo = scan.nextLine();

		System.out.print("ISBN: ");
		String isbn = scan.nextLine();

		System.out.print("Ano de Lançamento: ");
		int ano = Integer.parseInt(scan.nextLine());

		System.out.print("Código da Editora: ");
		int codEditora = Integer.parseInt(scan.nextLine());

		System.out.print("Código do Gênero: ");
		int codGenero = Integer.parseInt(scan.nextLine());

		LivroPOJO livro = new LivroPOJO(codLivro, titulo, isbn, ano, codEditora, codGenero);

		if (DaoManenger.LivroDAO.inserir(livro)) {
			System.out.println("Livro inserido com sucesso!");
		} else {
			System.out.println("Falha ao inserir livro.");
		}
	}

	private static void inserirEditora(Scanner scan) {
		timer(3);
		System.out.println(" ");
		System.out.print("Código da Editora: ");
		int codEditora = Integer.parseInt(scan.nextLine());

		System.out.print("Nome da Editora: ");
		String nomeEditora = scan.nextLine();

		System.out.print("CNPJ: ");
		int cnpj = Integer.parseInt(scan.nextLine());

		System.out.print("Telefone: ");
		int telefone = Integer.parseInt(scan.nextLine());

		System.out.print("Email: ");
		String email = scan.nextLine();

		System.out.print("CEP: ");
		int cep = Integer.parseInt(scan.nextLine());

		System.out.print("Site: ");
		String site = scan.nextLine();

		EditoraPOJO editora = new EditoraPOJO(codEditora, nomeEditora, cnpj, telefone, email, cep, site);

		if (DaoManenger.EditoraDAO.inserir(editora)) {
			System.out.println("Editora inserida com sucesso!");
		} else {
			System.out.println("Falha ao inserir editora.");
		}
	}

	private static void inserirUsuario(Scanner scan) {
		timer(3);
		System.out.println(" ");
		System.out.print("Código do Usuário: ");
		int codUsuario = Integer.parseInt(scan.nextLine());

		System.out.print("Nome do Usuário: ");
		String nomeUsuario = scan.nextLine();

		System.out.print("Senha (número): ");
		int senhaUsuario = Integer.parseInt(scan.nextLine());

		System.out.print("CPF: ");
		int cpf = Integer.parseInt(scan.nextLine());

		System.out.print("Telefone: ");
		int telefone = Integer.parseInt(scan.nextLine());

		System.out.print("Email: ");
		String email = scan.nextLine();

		System.out.print("CEP: ");
		int cep = Integer.parseInt(scan.nextLine());

		System.out.print("Tipo de Usuário (1-Funcionário, 2-Comum): ");
		int tipoUsuario = Integer.parseInt(scan.nextLine());

		UsuarioPOJO usuario = new UsuarioPOJO(codUsuario, nomeUsuario, senhaUsuario, cpf, telefone, email, cep,
				tipoUsuario);

		if (DaoManenger.UsuarioDAO.inserir(usuario)) {
			System.out.println("Usuário inserido com sucesso!");
		} else {
			System.out.println("Falha ao inserir usuário.");
		}
	}
	
	@SuppressWarnings("static-access")
	public static void deletarLivro(Scanner scan) {
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		System.out.println("##=====##  DELETAR LIVROS ##=====##");
		System.out.print("Digite o codigo do livro: ");
		scan.nextLine();
		int tituloPesquisa = scan.nextInt();
		DaoManenger.LivroDAO.deletarLivro(tituloPesquisa);
	}

	public static void deletarEditora(Scanner scan) {
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		System.out.println("##=====## DELETAR EDITORAS ##=====##");
		System.out.print("Digite codigo da editora:");
		scan.nextLine();
		int nomePesquisa = scan.nextInt();
		DaoManenger.EditoraDAO.deletarEditora(nomePesquisa);
	}

	public static void deletarAutor(Scanner scan) {
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		System.out.println("##=====## DELETAR AUTOR ##=====##");
		System.out.print("Digite codigo do Autor: ");
		int autorPesquisa = scan.nextInt();
		scan.nextLine();
		DaoManenger.AutorDAO.deletarAutor(autorPesquisa);
	}

	public static void deletarEmprestimo(Scanner scan) {
		timer(3);
		limpaTela();
		exibirNome();
		System.out.println(" ");
		System.out.println("##=====## DELETAR EMPRESTIMOS ##=====##");
		System.out.print("Digite o codigo do Emprestio: ");
		scan.nextLine();
		int emprestimoPesquisa = scan.nextInt();		
		DaoManenger.EmprestimoDAO.deletarEmprestio(emprestimoPesquisa);
	}
}
