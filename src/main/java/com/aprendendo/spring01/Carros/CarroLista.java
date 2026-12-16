package com.aprendendo.spring01.Carros;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;
@Component
public class CarroLista {
    private List<CarroModel> carros = new ArrayList<>();

    public List<CarroModel> getCarros() {
            return carros;
    }
}
