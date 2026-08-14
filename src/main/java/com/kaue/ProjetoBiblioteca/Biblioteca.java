package com.kaue.ProjetoBiblioteca;

import java.util.ArrayList;

public class Biblioteca {

ArrayList<Livro> livros;

    public Biblioteca() {
      this.livros = new ArrayList<>();
    }

public void cadastrarBibliotecario(String nome, String CPF, String senha, ArrayList<Bibliotecario> bibliotecario,Biblioteca biblioteca){

boolean cpfDuplicado = false;

for(int i=0; i<bibliotecario.size(); i++){

if(bibliotecario.get(i).getCpf().equals(CPF)){
    System.out.println("bibliotecario ja cadastrado");
    cpfDuplicado = true;
    break;
}
}

if(!cpfDuplicado){
Bibliotecario bibliotecarioValido = new Bibliotecario(nome,CPF,senha,biblioteca);

bibliotecario.add(bibliotecarioValido);
    System.out.println("Bibliotecario cadastrado com sucesso");
}

}    

public void cadastrarUsuario(String nome, String CPF,ArrayList<Usuario> usuarios){

boolean cpfDuplicado = false;

for(int i=0; i<usuarios.size(); i++){

if(usuarios.get(i).getCpf().equals(CPF)){

System.out.println("Usuario ja cadastrado");
cpfDuplicado = true;
break;   
}

}

if(!cpfDuplicado){
    Usuario usuarioValido = new Usuario(CPF,nome);
    usuarios.add(usuarioValido);
    System.out.println("Usuario cadastrado com sucesso");
}
}
    
public void cadstrarLivro(String titulo,String autor, int ISBN){

Livro livro = new Livro(titulo,autor,ISBN);

livros.add(livro);
    System.out.println("Livro cadastrado com sucesso");

} //feito

public void emprestarLivros(int ISBN, Usuario usuario){

boolean encontrou = false;
Livro livroEncontrado = null;

for(int i=0; i<livros.size();i++){

if(livros.get(i).getISBN()==ISBN){
encontrou = true;
livroEncontrado = livros.get(i);
break;
}    
}
if(!encontrou){
    System.out.println("Livro nao encontrado");
}

else if(!livroEncontrado.isDisponibilidade()){
   System.out.println("Livro nao disponivel para emprestimo");
}

else{
livroEncontrado.setDisponibilidade(false);
usuario.livrosPegos.add(livroEncontrado);
    System.out.println("Livro emprestado com sucesso");
}

} //feito

public void devolverLivro(int ISBN, Usuario usuario){

boolean encontrou = false;
Livro livroEncontrado = null;
boolean estaNaListaUsuario = false;

for(int i =0; i<livros.size(); i++){

if(livros.get(i).getISBN()==ISBN){

encontrou = true;
livroEncontrado = livros.get(i);
break;
}

}

for(int i=0; i<usuario.livrosPegos.size();i++){

if(usuario.livrosPegos.get(i).getISBN()==livroEncontrado.getISBN()){
estaNaListaUsuario = true;
break;
}    
    
}

if(!encontrou){
    System.out.println("Livro nao encontrado");
}

else if(!estaNaListaUsuario){
    System.out.println("Usuario nao possui es livro");
}

else{
livroEncontrado.setDisponibilidade(true);
usuario.livrosPegos.remove(livroEncontrado);
    System.out.println("Livro devolvido com sucesso");
}

} //feito

public void removerLivro(int ISBN){

boolean encontrou = false;

Livro livroEncontrado = null;

for(int i=0; i<livros.size();i++){

if(livros.get(i).getISBN()==ISBN){

encontrou = true;
livroEncontrado = livros.get(i);
break;
}   
    
}

if(!encontrou){
    System.out.println("Livro nao encontrado");
}

else if(!livroEncontrado.isDisponibilidade()){
    System.out.println("Livro em emprestimo no momento");

}

else{
livros.remove(livroEncontrado);
    
System.out.println("Livro removido com sucesso");
}
} //feito

public void buscarLivro(int ISBN){

boolean encontrou = false;

Livro livroEncontrado = null;

for(int i=0; i<livros.size(); i++){
if(livros.get(i).getISBN()==ISBN){
encontrou = true;
livroEncontrado = livros.get(i);
break;
}
}

if(!encontrou){
    System.out.println("Livro nao encontrado");
}

else{
livroEncontrado.Exibir();
}
    
} //feito

public void exibirLivros(){

for(int i =0; i<livros.size(); i++){

livros.get(i).Exibir();

}

} //feito

public Bibliotecario login(ArrayList<Bibliotecario> bibliotecario,String CPF, String senha){

boolean encontrou = false;
Bibliotecario valido = null;

for(int i=0; i<bibliotecario.size(); i++){

if(bibliotecario.get(i).getCpf().equals(CPF) && bibliotecario.get(i).getSenha().equals(senha)){

   encontrou = true;
   valido = bibliotecario.get(i);
   break;
}
}

if(encontrou){
System.out.println("Bem vindo:"+valido.getNome());
}

else{
    System.out.println("Bibliotecario nao encontrado");
}
return valido;

}


}
