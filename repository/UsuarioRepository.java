package repository;

import java.util.ArrayList;
import java.util.List;

import model.Usuario;

public class UsuarioRepository {
    
    private static List<Usuario> banco = new ArrayList<>();

    public Usuario salvar(Usuario usuario) {
        banco.add(usuario);
        return usuario;
    }

    public Usuario buscarPorId(int id) {
        for (Usuario usuario : banco) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }
        return null;
    }   

    public Usuario buscarPorCpf(String cpf) {
        for (Usuario usuario : banco) {
            if (usuario.getCpf().equals(cpf)) {
                return usuario;
            }
        }
        return null;
    }

    public Usuario buscarPorEmail(String email) {
        for (Usuario usuario : banco) {
            if (usuario.getEmail().equalsIgnoreCase(email)) {
                return usuario;
            }
        }
        return null;
    }

    public List<Usuario> buscarPorNome(String nome) {
        List<Usuario> resultados = new ArrayList<>();
        for (Usuario usuario : banco) {
            if (usuario.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultados.add(usuario);
            }
        }
        return resultados;
    }

    public List<Usuario> listarTodos() {
        return new ArrayList<>(banco);
    }

    public void atualizar(Usuario usuario) {
        for (int i = 0; i < banco.size(); i++) {
            if (banco.get(i).getId() == usuario.getId()) {
                banco.set(i, usuario);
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