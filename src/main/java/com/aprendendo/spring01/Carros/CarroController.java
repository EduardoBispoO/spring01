package com.aprendendo.spring01.Carros;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/carros")
public class CarroController {
    private final CarroLista carrolista;
    public CarroController (CarroLista carrolista){
        this.carrolista = carrolista;
    }

    @PostMapping("/registro")
    public String RegistrarCarro (@RequestBody CarroModel carro){
        for (CarroModel ca : carrolista.getCarros() ){
            if (ca.getNome().equalsIgnoreCase(carro.getNome())
            && ca.getModelo().equalsIgnoreCase(carro.getModelo())
            && ca.getTipo().equalsIgnoreCase(ca.getTipo())){
                return "Erro carro ja Registrado";
            }
            carrolista.getCarros().add(carro);
        }
        return "Carro registrado com sucesso!!!";

    }

}
