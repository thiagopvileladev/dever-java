package repository;

import java.util.ArrayList;
import java.util.List;

import model.Livro;

public class LivroRepository {
    
    private static List<Livro> banco = new ArrayList<>();
    
    public Livro salvar(Livro livro) {
        banco.add(livro);
        return livro;
    }

    public Livro buscarPorId(int id) {
        for (Livro livro : banco) {
            if (livro.getId() == id) {
                return livro;
            }
        }
        return null;
    }   

    public List<Livro> buscarPorNome(String nome) {
        List<Livro> resultados = new ArrayList<>();
        
        for (Livro livro : banco) {
            if (livro.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultados.add(livro);
            }
        }
        return resultados;
    }

    public List<Livro> listarTodos() {
        return new ArrayList<>(banco);
    }

    public void atualizar(Livro livro) {
        for (int i = 0; i < banco.size(); i++) {
            if (banco.get(i).getId() == livro.getId()) {
                banco.set(i, livro);
                break;
            }
        }
    }

    public void deletar(int id) {
        for (int i = 0; i < banco.size(); i++) {
            if (banco.get(i).getId() == id) {
                banco.remove(i);
                break;
            }
        }
    }
}