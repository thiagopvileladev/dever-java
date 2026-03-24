package repository;

import java.util.ArrayList;
import java.util.List;

import model.Emprestimo;

public class EmprestimoRepository {
    
    private static List<Emprestimo> banco = new ArrayList<>();
    
    public Emprestimo salvar(Emprestimo emprestimo) {
        banco.add(emprestimo);
        return emprestimo;
    }

    public Emprestimo buscarPorId(int id) {
        for (Emprestimo emprestimo : banco) {
            if (emprestimo.getId() == id) {
                return emprestimo;
            }
        }
        return null;
    }

    public List<Emprestimo> buscarPorUsuario(int usuarioId) {
        List<Emprestimo> resultados = new ArrayList<>();
        for (Emprestimo emprestimo : banco) {
            if (emprestimo.getUsuarioId() == usuarioId) {
                resultados.add(emprestimo);
            }
        }
        return resultados;
    }

    public List<Emprestimo> buscarEmprestimosAtivos(int usuarioId) {
        List<Emprestimo> resultados = new ArrayList<>();
        for (Emprestimo emprestimo : banco) {
            if (emprestimo.getUsuarioId() == usuarioId && emprestimo.isAtivo()) {
                resultados.add(emprestimo);
            }
        }
        return resultados;
    }

    public List<Emprestimo> listarTodos() {
        return new ArrayList<>(banco);
    }

    public List<Emprestimo> listarEmprestimosAtivos() {
        List<Emprestimo> resultados = new ArrayList<>();
        for (Emprestimo emprestimo : banco) {
            if (emprestimo.isAtivo()) {
                resultados.add(emprestimo);
            }
        }
        return resultados;
    }

    public void atualizar(Emprestimo emprestimo) {
        for (int i = 0; i < banco.size(); i++) {
            if (banco.get(i).getId() == emprestimo.getId()) {
                banco.set(i, emprestimo);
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