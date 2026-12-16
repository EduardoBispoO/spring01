package com.aprendendo.spring01.Carros;

import com.aprendendo.spring01.Emprestimo.EmprestimoModel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class CarroModel {

    private long Id;
    private String nome;
    private String Modelo;
    private String tipo;
    private List<CarroModel> Carros;
    public void CarrosLista (List<CarroModel> Carros) {
        this.Carros = Carros;
    }



}
