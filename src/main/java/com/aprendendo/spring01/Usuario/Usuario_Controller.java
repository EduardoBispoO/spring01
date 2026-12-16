package com.aprendendo.spring01.Usuario;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/usuario")
public class Usuario_Controller {
    private List<Usuario_Model> Usuarios = new ArrayList<>();
    @GetMapping("/cadastro")
    public String mostrarCadastro (){
        return "se cadastre aqui!!!";
    }
    @PostMapping("/cadastro")
    public String FazerCadastro (@RequestBody Usuario_Model usuario){
        for (Usuario_Model u : Usuarios){
            if (u.getEmail().equals(usuario.getEmail())){
                return "Este email ja foi cadastrado!!!";
            }
            Usuarios.add(usuario);
        }

        return "Usuario cadastrado com sucesso";
    }

    @GetMapping("/login")
    public String mostrarLogin (){
        return "Seja bem vindo novamente!!!, Faça seu login aqui";
    }
    @PostMapping("/login")
    public String FazerLogin (@RequestBody Usuario_Model usuario){
        for (Usuario_Model u : Usuarios){
            if (u.getEmail().equals(usuario.getEmail()) && u.getSenha().equals(usuario.getSenha())){
                return "Usuario logado com sucesso!!!";
            }

        }
        return "Usuario não existente";
    }
}
