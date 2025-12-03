package daos;

public class DaoManenger {
	public static LivroDAO LivroDAO = new LivroDAO();
	public static autorDAO AutorDAO = new autorDAO();
	public static GeneroDAO GeneroDAO = new GeneroDAO();
	public static UsuarioDAO UsuarioDAO = new UsuarioDAO();
	public static LivroAutorDAO LivroAutorDAO = new LivroAutorDAO();
	public static LivroFisicoDAO LivroFisicoDAO = new LivroFisicoDAO();
	public static EditoraDAO EditoraDAO = new EditoraDAO();
	public static EmprestimoDAO EmprestimoDAO = new EmprestimoDAO();
	public static int codigoTipo;
}
