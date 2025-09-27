package com.throw_ex.PracticalExample.Client;

import java.io.IOException;

import com.throw_ex.PracticalExample.Services.IUsuarioClient;

public class UsuarioClient implements IUsuarioClient {
    public String BuscarUsuarioPorId(int id) throws IOException {
        //Simular chamada a outro sistema que pode falhar
        if(id == 0) throw new IOException("Erro de comunicação com sistema externo");
        
        if(id == 100) return null;

        return "João da Silva";
    }
}
