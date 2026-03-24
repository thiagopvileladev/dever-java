package service;

import java.util.ArrayList;
import java.util.List;

import model.Usuario;
import repository.UsuarioRepository;

public class UsuarioService {
    private UsuarioRepository usuarioRepository;

    public UsuarioService() {
        this.usuarioRepository = new UsuarioRepository();
    }

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario cadastrar(Usuario usuario) {
        if (usuario.getId() <= 0 || usuario.getNome() == null || usuario.getNome().isEmpty()) {
            return null;
        }
        
        if (buscarPorCpf(usuario.getCpf()) != null) {
            return null;
        }

        if (buscarPorEmail(usuario.getEmail()) != null) {
            return null;
        }

        return usuarioRepository.salvar(usuario);
    }

    public Usuario buscarPorId(int id) {
        return usuarioRepository.buscarPorId(id);
    }

    public Usuario buscarPorCpf(String cpf) {
        if (cpf == null || cpf.isEmpty()) {
            return null; 
        }
        return usuarioRepository.buscarPorCpf(cpf);
    }

    public Usuario buscarPorEmail(String email) {
        if (email == null || email.isEmpty()) {
            return null;
        }
        return usuarioRepository.buscarPorEmail(email);
    }

    public List<Usuario> buscarPorNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            return new ArrayList<>();
        }
        return usuarioRepository.buscarPorNome(nome);
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.listarTodos();
    }

    public void alterar(Usuario usuario) {
        Usuario existente = buscarPorId(usuario.getId());
        if (existente != null) {
            usuarioRepository.atualizar(usuario);
        }
    }

    public void remover(int id) {
        Usuario existente = buscarPorId(id);
        if (existente != null) {
            usuarioRepository.deletar(id);
        }
    }

    public UsuarioRepository getUsuarioRepository() {
        return usuarioRepository;
    }

    public void setUsuarioRepository(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
}