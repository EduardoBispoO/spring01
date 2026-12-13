package com.aprendendo.spring01.Model;

import jakarta.persistence.*;


@Entity
@Table(name = "tb_cadastro")
public class Usuario_Model{

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
     private long id;
     private String nome;
     private String email;
     private int idade;

    public Usuario_Model() {

    }

    public Usuario_Model(String nome, String email, int idade) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
