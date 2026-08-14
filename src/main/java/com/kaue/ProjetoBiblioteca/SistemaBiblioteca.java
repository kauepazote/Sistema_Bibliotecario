package com.kaue.ProjetoBiblioteca;
import java.util.ArrayList;
import java.util.Scanner;

public class SistemaBiblioteca {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        ArrayList<Usuario> usuarios = new ArrayList<>();
        ArrayList<Bibliotecario> bibliotecario = new ArrayList<>();
        Biblioteca biblioteca = new Biblioteca();
        Bibliotecario logado = null;
        
        //Bibliotecario teste = new Bibliotecario("Vi","138","182");
        
        Usuario novoU = new Usuario("Kaue","245");
        usuarios.add(novoU);

        boolean cadastrar = true;

        do{

            System.out.println("-------Cadastro de bibliotecarios-------");
            System.out.println("-------MENU-----------");
            System.out.println("1-Cadastrar Bibliotecario");
            System.out.println("2-Entrar no sistema da biblioteca");
            int resposta = leitor.nextInt();
            leitor.nextLine();

            switch(resposta){

                case 1->{

                    System.out.println("Digite seu CPF:");
                    String CPF = leitor.nextLine();

                Bibliotecario valido = Validacao.validar(bibliotecario, CPF);

                    if(valido==null){

                    System.out.println("Digite seu nome:");
                    String nome = leitor.nextLine();


                    System.out.println("Digite sua senha:");
                    String senha = leitor.nextLine();

                    Bibliotecario novo = new Bibliotecario(nome,CPF,senha,biblioteca);
                    bibliotecario.add(novo);

                        System.out.println("Usuario cadastrado com sucesso");

                    }

                }
                case 2->{
                cadastrar = false;
                }

            }

        }while(cadastrar);

        boolean rodando = true;

        do {

            System.out.println("-----------Menu Biblioteca-------------");
            System.out.println("Digite quem deseja entrar:");
            System.out.println("1-Usuario");
            System.out.println("2-Bibliotecario");
            System.out.println("3-Sair");
            System.out.println("----------------------------------------");
            int resp = leitor.nextInt();
            leitor.nextLine();

            switch (resp) {

             case 1 -> {
              System.out.println("Digite seu CPF:");
                String CPF = leitor.nextLine();

              Usuario usuario = Validacao.validarCPF(usuarios, CPF);

            if (usuario != null){
                
                boolean noMenuAluno = true;
                do {
                 System.out.println("1-Realizar emprestimo");
                 System.out.println("2-Devolver livro");
                 System.out.println("3-Buscar livro");
                 System.out.println("4-Meus livros");
                 System.out.println("5-Sair");

                int opcao = leitor.nextInt();

                switch (opcao) {

                 case 1 -> {
                 if(Validacao.verificarLogin(logado)){
                 System.out.println("Digite o ISBN do livro:");
                 int ISBN = leitor.nextInt();

                 logado.emprestarLivro(ISBN, usuario);
                 }
                }

               case 2 -> {
                if(Validacao.verificarLogin(logado)){
                System.out.println("Digite o ISBN do livro que deseja devolver:");
                int ISBN = leitor.nextInt();

                logado.devolverLivro(ISBN, usuario);
                }
                
                }

                case 3 -> {
                if(Validacao.verificarLogin(logado)){
                System.out.println("Digite o ISBN do livro:");
                int ISBN = leitor.nextInt();

                logado.procurarLivro(ISBN);
                }
                }

               case 4 -> {
               usuario.exibirLivrosusuario();
                }

                case 5 -> {
                System.out.println("Ate mais");
                noMenuAluno = false;
                }
                }

            } while (noMenuAluno);
            
            }
            }

            case 2 -> {

            System.out.println("Digite seu CPF:");
            String cpf = leitor.nextLine();

            System.out.println("Digite sua senha:");
            String senha = leitor.nextLine();

           logado = Bibliotecario.Login(biblioteca, bibliotecario, cpf, senha);

            if (logado != null) {
            boolean noMenuBibliotecario = true;
            do {

            System.out.println("1-Cadastrar Livro");
            System.out.println("2-Remover Livro");
            System.out.println("3-Listar livros");
            System.out.println("4-Buscar livro");
            System.out.println("5-Cadastrar aluno");
            System.out.println("6-Sair");

            int resposta = leitor.nextInt();
            leitor.nextLine();

            switch (resposta) {

            case 1 -> {
            System.out.println("digite o ISBN do livro");
            int ISBN = leitor.nextInt();
            leitor.nextLine();
            System.out.println("digite o autor do livro:");
            String autor = leitor.nextLine();
            System.out.println("Digite o titulo do livro:");
            String titulo = leitor.nextLine();
            logado.cadastrarLivros(titulo, autor, ISBN);
            }

            case 2 -> {
            System.out.println("Digite o ISBN do livro:");
            int ISBN = leitor.nextInt();

            logado.removerLivro(ISBN);
            }

           case 3 -> {
           logado.exibirLivros();
            }

            case 4 -> {
            logado.exibirLivros();
            }

            case 5 -> {

                System.out.println("Digite o CPF do aluno:");
                String CPF = leitor.nextLine();

            Usuario novo = Validacao.validarCPF(usuarios, CPF);

            if(novo==null){
                System.out.println("Digite seu nome:");
                String nome = leitor.nextLine();

            novo = new Usuario(CPF,nome);
            usuarios.add(novo);
            }

            }
            
            case 6->{
            System.out.println("Ate mais");
            noMenuBibliotecario = false;
            }

            }

            } while(noMenuBibliotecario);
            }
            }

            case 3 -> {
            System.out.println("Ate mais");
            rodando = false;
            }
             }

        } while(rodando);
    }
}                                                                                                                                                                                    