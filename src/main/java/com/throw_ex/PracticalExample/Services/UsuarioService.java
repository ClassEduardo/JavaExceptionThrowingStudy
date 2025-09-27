package com.throw_ex.PracticalExample.Services;

import java.io.IOException;

import com.throw_ex.PracticalExample.Controller.IUsuarioService;
import com.throw_ex.PracticalExample.Controller.UsuarioNaoEncontradoException;

public class UsuarioService implements IUsuarioService {
    private final IUsuarioClient usuarioClient; 

    public UsuarioService(IUsuarioClient _iUsuarioClient){
        this.usuarioClient = _iUsuarioClient;
    }

    public String ObterNomeUsuario(int id) throws UsuarioNaoEncontradoException {
        try {
            String nome = usuarioClient.BuscarUsuarioPorId(id);

            if (nome == null) {
                throw new UsuarioNaoEncontradoException("Usuário com id " + id + " não encontrado.");
            }

            return nome;
        } catch (IOException e) {
            // Aqui decido propagar como RuntimeException ou transformar em minha própria exception
            throw new RuntimeException("Erro ao acessar sistema externo", e);
        }
    }
}
