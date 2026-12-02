package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import excecoes.ItemIndisponivelException;
import excecoes.LimiteEmprestimosException;
import excecoes.NaoEncontradoException;
import modelo.Biblioteca;
import modelo.Dvd;
import modelo.Emprestimo;
import modelo.ItemAcervo;
import modelo.Livro;
import modelo.Revista;
import modelo.TipoUsuario;
import modelo.Usuario;

public class Main {
    public static void main(String[] args) {

        Biblioteca b1 = new Biblioteca();

        b1.novoItem(new Livro(1, "O nome do vento", "Patrick Rothfuss", "978-8599296493"));
        b1.novoItem(new Revista(2, "Veja", 105));
        b1.novoItem(new Dvd(3, "Catch Me If You Can", 141));
        b1.novoItem(new Livro(4, "Crime e Castigo", "Fiodor Dotoievski", "978-85-7326-646-7"));

        b1.novoUsuario(new Usuario(202601, "Davi Brito",TipoUsuario.PROFESSOR));
        b1.novoUsuario(new Usuario(202602, "Maria Joaquina", TipoUsuario.ALUNO));
        b1.novoUsuario(new Usuario(202603, "Ivan", TipoUsuario.PROFESSOR));
        
        int opcao = 0;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println(
                "1 - Cadastrar item\n" + 
                "2 - Cadastrar usuário\n" + 
                "3 - Emprestar\n" + 
                "4 - Devolver\n" + 
                "5 - Listar acervo\n" + 
                "6 - Listar empréstimos\n" +
                "0 - Sair"
            );

            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Opção escolhida: " + opcao);
                    break;
                
                case 2:
                    System.out.println("Opção escolhida: " + opcao);
                    break;

                case 3:
                    System.out.println("Opção escolhida: " + opcao);
                    break;

                case 4: 
                    System.out.println("Opção escolhida: " + opcao);
                    break;

                case 5:
                    System.out.println("Opção escolhida: " + opcao);
                    break;

                case 6:
                    System.out.println("Opção escolhida: " + opcao);
                    break;

                case 0:
                    System.out.println("Saindo do menu");
                    break;
            
                default:
                    break;
            }

        } while (opcao != 0);
   
    }
}
