
package com.kaue.ProjetoBiblioteca;

public class Livro {
 
private String titulo;
private String autor;
private int ISBN;
private boolean disponibilidade = true;

    public Livro(String titulo, String autor, int ISBN) {
        this.titulo = titulo;
        this.autor = autor;
        this.ISBN = ISBN;
    }


    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getISBN() {
        return ISBN;
    }

    public void setISBN(int ISBN) {
        this.ISBN = ISBN;
    }

    public boolean isDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }
   
    
public void Exibir(){

    System.out.println("--------------------------");
    System.out.println("Titulo:"+this.titulo);
    System.out.println("Autor:"+this.autor);
    System.out.println("ISBN:"+this.ISBN);
    System.out.println("Disponibilidade:"+this.disponibilidade);


}

}
