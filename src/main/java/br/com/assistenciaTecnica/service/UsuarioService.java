package br.com.assistenciaTecnica.service;

import java.util.ArrayList;
import java.util.List;

import br.com.assistenciaTecnica.model.Usuario;

public class UsuarioService {

    private List<Usuario> usuarios = new ArrayList<>();

    public UsuarioService() {

    }

    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Usuario buscarPorId(int id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }

        return null;
    }

    public List<Usuario> listarUsuarios() {
        return usuarios;
    }

    public boolean removerUsuario(int id) {
        return usuarios.removeIf(usuario -> usuario.getId() == id);
    }

    public Usuario autenticarUsuario(String nomeUsuario, String senha) {
        for (Usuario usuario : usuarios) {
            if (usuario.autenticar(nomeUsuario, senha)) {
                return usuario;
            }
        }

        return null;
    }
}