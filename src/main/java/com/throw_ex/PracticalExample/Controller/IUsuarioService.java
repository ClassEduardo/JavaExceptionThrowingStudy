package com.throw_ex.PracticalExample.Controller;

import org.springframework.stereotype.Service;

@Service
public interface IUsuarioService {
    String ObterNomeUsuario(int id) throws UsuarioNaoEncontradoException;
}
