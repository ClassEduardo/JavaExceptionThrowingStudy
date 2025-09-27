package com.throw_ex.PracticalExample.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.throw_ex.PracticalExample.Client.UsuarioClient;
import com.throw_ex.PracticalExample.Services.IUsuarioClient;
import com.throw_ex.PracticalExample.Services.UsuarioService;

@RestController
@RequestMapping("/users")
public class UsuarioController {
    private final IUsuarioService _usuarioService;
    
    public UsuarioController(IUsuarioService iUsuarioService) {
        this._usuarioService = iUsuarioService;
    }
    
    @GetMapping("/{id}")
    public void BuscarUsuario(int id){
        try {
            String nome = _usuarioService.ObterNomeUsuario(id);
            System.out.println("Usuário encontrado: " + nome);
        } catch (UsuarioNaoEncontradoException e) {
            System.out.println("404 Not Found: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("500 Internal Server Error: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        final IUsuarioClient _usuarioClient = new UsuarioClient();
        final IUsuarioService _usuarioService = new UsuarioService(_usuarioClient);
        UsuarioController controller = new UsuarioController(_usuarioService);

        controller.BuscarUsuario(1);     // Sucesso
        controller.BuscarUsuario(999);   // Usuário não encontrado
        controller.BuscarUsuario(0);     // Erro de comunicação
    }
}
