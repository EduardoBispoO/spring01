package com.aprendendo.spring01.Emprestimo;

import com.aprendendo.spring01.Carros.CarroModel;
import com.aprendendo.spring01.Enum.Status;
import com.aprendendo.spring01.Usuario.Usuario_Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmprestimoModel {

    private long id ;
    private int duracao;
    private Status status;

    private Usuario_Model usuario;

    private CarroModel carro;



}
