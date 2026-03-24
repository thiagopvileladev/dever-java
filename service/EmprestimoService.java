package service;

import java.time.LocalDate;
import java.util.List;

import model.Emprestimo;
import model.Livro;
import model.Usuario;
import repository.EmprestimoRepository;
import repository.LivroRepository;
import repository.UsuarioRepository;

public class EmprestimoService {
    private EmprestimoRepository emprestimoRepository;
    private UsuarioRepository usuarioRepository;
    private LivroRepository livroRepository;
    private static int proximoId = 1;

    public EmprestimoService() {
        this.emprestimoRepository = new EmprestimoRepository();
        this.usuarioRepository = new UsuarioRepository();
        this.livroRepository = new LivroRepository();
    }

    public EmprestimoService(EmprestimoRepository emprestimoRepository, 
                             UsuarioRepository usuarioRepository, 
                             LivroRepository livroRepository) {
        this.emprestimoRepository = emprestimoRepository;
        this.usuarioRepository = usuarioRepository;
        this.livroRepository = livroRepository;
    }

    public Emprestimo realizarEmprestimo(int usuarioId, int livroId, int diasEmprestimo) {
        Usuario usuario = usuarioRepository.buscarPorId(usuarioId);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não encontrado.");
        }

        Livro livro = livroRepository.buscarPorId(livroId);
        if (livro == null) {
            throw new IllegalArgumentException("Livro não encontrado.");
        }

        if (livro.getQuantidade() <= 0) {
            throw new IllegalStateException("O livro selecionado não possui cópias disponíveis.");
        }

        List<Emprestimo> ativosDoUsuario = emprestimoRepository.buscarEmprestimosAtivos(usuarioId);
        for (Emprestimo e : ativosDoUsuario) {
            if (e.getLivroId() == livroId) {
                throw new IllegalStateException("O usuário já possui um empréstimo ativo para este livro.");
            }
        }

        livro.setQuantidade(livro.getQuantidade() - 1);
        livroRepository.atualizar(livro); 

        LocalDate dataAtual = LocalDate.now();
        LocalDate dataPrevista = dataAtual.plusDays(diasEmprestimo);
        
        Emprestimo novoEmprestimo = new Emprestimo(proximoId, usuarioId, livroId, dataAtual, dataPrevista);
        proximoId++;
        
        return emprestimoRepository.salvar(novoEmprestimo);
    }

    public void devolverLivro(int emprestimoId) {
        Emprestimo emprestimo = emprestimoRepository.buscarPorId(emprestimoId);
        if (emprestimo == null) {
            throw new IllegalArgumentException("Empréstimo não encontrado.");
        }

        if (!emprestimo.isAtivo()) {
            throw new IllegalStateException("Este empréstimo já foi finalizado.");
        }

        emprestimo.setAtivo(false);
        emprestimo.setDataDevolucaoReal(LocalDate.now());

        Livro livro = livroRepository.buscarPorId(emprestimo.getLivroId());
        if (livro != null) {
            livro.setQuantidade(livro.getQuantidade() + 1);
            livroRepository.atualizar(livro);
        }

        emprestimoRepository.atualizar(emprestimo);
    }

    public boolean verificarAtraso(int emprestimoId) {
        Emprestimo emprestimo = emprestimoRepository.buscarPorId(emprestimoId);
        
        // Retorna false se não existe ou se já foi devolvido
        if (emprestimo == null || !emprestimo.isAtivo()) {
            return false;
        }
        
        // Retorna true apenas se a data atual for maior que a prevista e ainda estiver ativo
        return LocalDate.now().isAfter(emprestimo.getDataDevolucaoPrevista());
    }

    public List<Emprestimo> buscarEmprestimosDoUsuario(int usuarioId) {
        return emprestimoRepository.buscarPorUsuario(usuarioId);
    }

    public List<Emprestimo> buscarEmprestimosAtivosDoUsuario(int usuarioId) {
        return emprestimoRepository.buscarEmprestimosAtivos(usuarioId);
    }

    public List<Emprestimo> listarTodosEmprestimos() {
        return emprestimoRepository.listarTodos();
    }

    public List<Emprestimo> listarEmprestimosAtivos() {
        return emprestimoRepository.listarEmprestimosAtivos();
    }

    public Emprestimo buscarPorId(int id) {
        return emprestimoRepository.buscarPorId(id);
    }
}