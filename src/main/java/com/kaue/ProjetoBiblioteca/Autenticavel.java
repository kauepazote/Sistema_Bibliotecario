package com.kaue.ProjetoBiblioteca;

import java.util.ArrayList;

public interface Autenticavel {
    
public static Bibliotecario Login(ArrayList<Bibliotecario> bibliotecario, String CPF,String senha){

boolean encontrou = false;
Bibliotecario valido = null;

for(int i=0; i<bibliotecario.size(); i++){

if(bibliotecario.get(i).getCpf().equals(CPF) && bibliotecario.get(i).getSenha().equals(senha)){

encontrou = true;
 valido = bibliotecario.get(i);
 System.out.println("Bem vindo:"+valido.getNome());
 break;
    
}
    
}

if(!encontrou){

    System.out.println("Bibliotecario nao encontrado");   
 
}

return valido;  
}     
}
