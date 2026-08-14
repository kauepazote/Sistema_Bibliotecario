package com.kaue.ProjetoBiblioteca;

import java.util.ArrayList;

public class Validacao {

public static Usuario validarCPF(ArrayList<Usuario> usuarios, String CPF){

boolean encontrou = false;

Usuario valido = null;

for(int i=0; i<usuarios.size(); i++){

if(usuarios.get(i).getCpf().equals(CPF)){
 encontrou = true;
 valido = usuarios.get(i);
 System.out.println("Bem vindo:"+valido.getNome());
}

}

if(!encontrou){
    System.out.println("Usuario nao encontrado");
}

return valido;
}

public static Bibliotecario validar(ArrayList<Bibliotecario> bibliotecario, String CPF ){

boolean encontrou = false;
Bibliotecario valido = null;

for(int i =0; i<bibliotecario.size(); i++){

if(bibliotecario.get(i).getCpf().equals(CPF)){
    System.out.println("usuario ja cadastrado");
    valido = bibliotecario.get(i);
    encontrou = true;
    return valido;
}
}

if(!encontrou){

}
return valido;

}

public static boolean verificarLogin(Bibliotecario logado){

if(logado==null){
    System.out.println("Bibliotecario nao logado no momento. Tente mais tarde");
    return false;
} 

return true;

}
   
}
