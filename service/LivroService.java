package service;

import java.util.ArrayList;
import java.util.List;

import model.Livro;
import repository.LivroRepository;

public class LivroService {
    private LivroRepository livroRepository;

    public LivroService() {
        this.livroRepository = new LivroRepository();
    }

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public Livro cadastrar(Livro livro) {
        if (livro.getId() > 0 && livro.getNome() != null && !livro.getNome().isEmpty()) {
            return livroRepository.salvar(livro);
        }
        return null;
    }

    public Livro buscarPorId(int id) {
        return livroRepository.buscarPorId(id);
    }

    public List<Livro> buscarPorNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            return new ArrayList<>();
        }
        return livroRepository.buscarPorNome(nome);
    }

    public List<Livro> listarTodos() {
        return livroRepository.listarTodos();
    }

    public void alterar(Livro livro) {
        Livro existente = buscarPorId(livro.getId());
        if (existente != null) {
            livroRepository.atualizar(livro);
        }
    }

    public void remover(int id) {
        Livro existente = buscarPorId(id);
        if (existente != null) {
            livroRepository.deletar(id);
        }
    }

    public LivroRepository getLivroRepository() {
        return livroRepository;
    }

    public void setLivroRepository(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }
}