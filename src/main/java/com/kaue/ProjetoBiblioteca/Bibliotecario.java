package com.kaue.ProjetoBiblioteca;

import java.util.ArrayList;

public class Bibliotecario extends Usuario{

private Livro livro;
private Biblioteca biblioteca;
private String senha;
    
    public Bibliotecario(String nome, String cpf, String senha, Biblioteca biblioteca) {
        super(nome,cpf);
        this.senha = senha;
        this.biblioteca = biblioteca;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
    
public void cadastrarLivros(String titulo, String autor, int ISBN){
    
biblioteca.cadstrarLivro(titulo,autor,ISBN);
    
} //feito

public void removerLivro(int ISBN){
   
biblioteca.removerLivro(ISBN);

} ///feito

public void emprestarLivro(int ISBN, Usuario usuario){

biblioteca.emprestarLivros(ISBN, usuario);

} //feito
 
public void devolverLivro(int ISBN, Usuario usuario){

biblioteca.devolverLivro(ISBN, usuario);


}

public void procurarLivro(int ISBN){
biblioteca.buscarLivro(ISBN);
}

public void exibirLivros(){

biblioteca.exibirLivros();

}

public static Bibliotecario Login(Biblioteca biblioteca,ArrayList<Bibliotecario> bibliotecario, String CPF,String senha){

return biblioteca.login(bibliotecario, CPF, senha);

}

}
