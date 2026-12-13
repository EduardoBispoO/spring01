package com.aprendendo.spring01.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Usuario_Controller {
    @GetMapping("/boasvindas")
    public String boasVindas (){
        return "Essa é minha primeira mensagem";
    }
}
