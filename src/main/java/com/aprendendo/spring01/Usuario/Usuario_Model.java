package com.aprendendo.spring01.Usuario;

import com.aprendendo.spring01.Emprestimo.EmprestimoModel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@AllArgsConstructor
@NoArgsConstructor
@Data
public class Usuario_Model{

     private String nome;
     private String email;
     private String senha;


}
