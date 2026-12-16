package com.aprendendo.spring01.Emprestimo;

import com.aprendendo.spring01.Carros.CarroLista;
import com.aprendendo.spring01.Carros.CarroModel;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emprestimo")
public class EmprestimoController {
    private final CarroLista carrolista;
    public EmprestimoController (CarroLista carrolista){
        this.carrolista = carrolista;
    }
    public List<CarroModel> listarCarro (){
        return carrolista.getCarros();
    }
    @PostMapping("/escolher")
    public String EscolherCarro (@RequestBody CarroModel Carro){
        for (CarroModel ca: listarCarro()){
            if (ca.getNome().equalsIgnoreCase(Carro.getNome())
            && ca.getTipo().equalsIgnoreCase(Carro.getTipo())
            && ca.getModelo().equalsIgnoreCase(Carro.getModelo())){
                listarCarro().remove(ca);
                return "Carro emprestado com sucesso";
            }
        }
        return "Erro carro nao existente";
    }
}

