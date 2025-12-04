package org.example;

import java.util.Scanner;

public class Usuario {
    private String nome;
    private int idade;
    private String email;

    public Usuario(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    public String getName() {
        return nome;
    }

    public int getAge() {
        return idade;
    }

    public String getEmail() {
        return email;
    }

}
