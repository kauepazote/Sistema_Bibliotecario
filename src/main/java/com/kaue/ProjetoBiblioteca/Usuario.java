package com.kaue.ProjetoBiblioteca;

import java.util.ArrayList;

public class Usuario {
 
private String nome;
private String cpf;
ArrayList<Livro> livrosPegos;
public static int quantidadeUsuario;

    public Usuario(String nome, String cpf) {
    quantidadeUsuario++; 
    this.nome = nome;
     this.cpf = cpf;
     this.livrosPegos = new ArrayList<>();
    }

    public Usuario() {
    }
    
    

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }


public void exibirInfo(){
  
    System.out.println("Nome:"+this.nome);
    System.out.println("CPF:"+this.cpf);
}

public void exibirLivrosusuario(){

for(int i=0; i<livrosPegos.size(); i++){

    System.out.println("--------------------------------------");
    System.out.println("Titulo:"+livrosPegos.get(i).getTitulo());
    System.out.println("Autor:"+livrosPegos.get(i).getAutor());
    System.out.println("ISBN:"+livrosPegos.get(i).getISBN());
   
}
}
    
}
