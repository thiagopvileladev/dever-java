import controller.LivroController;
import controller.UsuarioController;
import model.Emprestimo;
import model.Livro;
import model.Usuario;
import service.EmprestimoService; 

public class Main {
    public static void main(String[] args) {
        LivroController livroController = new LivroController();
        UsuarioController usuarioController = new UsuarioController();
        EmprestimoService emprestimoService = new EmprestimoService(); 

        try {
            Livro livro1 = new Livro();
            livro1.setId(1);
            livro1.setNome("O Senhor dos Aneis");
            livro1.setAutor("J.R.R. Tolkien");
            livro1.setQuantidade(2);


            Livro livro2 = new Livro();
            livro2.setId(2);
            livro2.setNome("1984");
            livro2.setAutor("George Orwell");
            livro2.setQuantidade(1);

            livroController.cadastrar(livro1);
            livroController.cadastrar(livro2);

            Usuario usuario1 = new Usuario(1, "Ana Silva", "ana@email.com", "12345678901", "999999999");
            Usuario usuario2 = new Usuario(2, "Carlos Souza", "carlos@email.com", "98765432100", "888888888");
            usuarioController.cadastrar(usuario1);
            usuarioController.cadastrar(usuario2);

            System.out.println("--- LISTA DE LIVROS ---");
            System.out.println(livroController.listarTodos());
            
            System.out.println("\n--- LISTA DE USUARIOS ---");
            System.out.println(usuarioController.listarTodos());

            System.out.println("\n--- REALIZANDO EMPRESTIMO ---");
            Emprestimo emp1 = emprestimoService.realizarEmprestimo(1, 1, 7);
            System.out.println(emp1);

            System.out.println("\n--- LIVRO APOS EMPRESTIMO (Qtd deve diminuir) ---");
            System.out.println(livroController.buscarPorId(1));

            System.out.println("\n--- VERIFICANDO ATRASO ---");
            System.out.println("Esta em atraso? " + emprestimoService.verificarAtraso(emp1.getId()));

            System.out.println("\n--- TODOS OS EMPRESTIMOS ---");
            System.out.println(emprestimoService.listarTodosEmprestimos());

            System.out.println("\n--- DEVOLVENDO LIVRO ---");
            emprestimoService.devolverLivro(emp1.getId());
            
            System.out.println("\n--- LIVRO APOS DEVOLUCAO (Qtd deve aumentar) ---");
            System.out.println(livroController.buscarPorId(1));
            
            System.out.println("\n--- TESTANDO REGRAS DE NEGOCIO ---");

            emprestimoService.realizarEmprestimo(2, 2, 5);
 
            emprestimoService.realizarEmprestimo(2, 2, 5);

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro de validacao esperado: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }
}