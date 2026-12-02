package app;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import excecoes.CadastroDuplicadoException;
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
        try{
            b1.novoItem(new Livro(1, "O nome do vento", "Patrick Rothfuss", "978-8599296493"));
            b1.novoItem(new Revista(2, "Veja", 105));
            b1.novoItem(new Dvd(3, "Catch Me If You Can", 141));
            b1.novoItem(new Livro(4, "Crime e Castigo", "Fiodor Dotoievski", "978-85-7326-646-7"));
            b1.novoUsuario(new Usuario(202601, "Davi Brito",TipoUsuario.PROFESSOR));
            b1.novoUsuario(new Usuario(202602, "Maria Joaquina", TipoUsuario.ALUNO));
            b1.novoUsuario(new Usuario(202603, "Ivan", TipoUsuario.PROFESSOR));
        } catch(CadastroDuplicadoException e){
            System.out.println("Erro: " + e.getMessage());
        }
              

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
            try{
                opcao = sc.nextInt();

                switch (opcao) {
                    case 1: {
                        System.out.println("Digite o tipo de item que será cadastrado: \n1 - Livro \n2 - Revista \n3 - DVD");
                        int numTipo = sc.nextInt();
                        System.out.println("Digite código do item: ");
                        int codigo = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Digite o título: ");
                        String titulo = sc.nextLine();

                        if (numTipo == 1){
                            System.out.println("Digite o autor: ");
                            String autor = sc.nextLine();
                            System.out.println("Digite o ISBN: ");
                            String isbn = sc.nextLine();

                            try{
                                b1.novoItem(new Livro(codigo, titulo, autor, isbn));
                                System.out.println("Item cadastrado com sucesso");
                            } catch (CadastroDuplicadoException e){
                                System.out.println("Erro: " + e.getMessage());
                            }
                        } else if (numTipo == 2){
                            System.out.println("Digite a edição: ");
                            int edicao = sc.nextInt();
                            sc.nextLine();

                            try{
                                b1.novoItem(new Revista(codigo, titulo, edicao));
                                System.out.println("Item cadastrado com sucesso");
                            } catch (CadastroDuplicadoException e){
                                System.out.println("Erro: " + e.getMessage());
                            }
                        } else if (numTipo == 3){
                            System.out.println("Digite a duração: ");
                            int duracao = sc.nextInt();
                            sc.nextLine();

                            try{
                                b1.novoItem(new Dvd(codigo, titulo, duracao));
                                System.out.println("Item cadastrado com sucesso");
                            } catch (CadastroDuplicadoException e){
                                System.out.println("Erro: " + e.getMessage());
                            }
                        } else {
                            System.out.println("Opção inválida");
                            break;
                        }
                        
                        break;
                    }
                    case 2: {
                        System.out.println("Digite o número da matrícula: ");
                        int matricula = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Digite o nome do usuário: ");
                        String nome = sc.nextLine();
                        System.out.println("Digite o perfil do usuário: \n1 - Professor \n2 - Aluno");
                        int numPerfil = sc.nextInt();
                        TipoUsuario tipoUsuario;
                        if (numPerfil == 1) {
                            tipoUsuario = TipoUsuario.PROFESSOR;
                        } else if (numPerfil == 2) {
                            tipoUsuario = TipoUsuario.ALUNO;
                        } else {
                            System.out.println("Opção inválida");
                            break;
                        }
                        try{
                            b1.novoUsuario(new Usuario(matricula, nome, tipoUsuario));
                            System.out.println("Usuário cadastrado com sucesso");
                        }catch(CadastroDuplicadoException e){
                            System.out.println("Erro: " + e.getMessage());
                        }
                        
                        break;
                    }
                    case 3: {
                        System.out.println("Digite a matrícula: ");
                        int matricula = sc.nextInt();
                        System.out.println("Digite o código do item para empréstimo: ");
                        int codigo = sc.nextInt();

                        try {
                            b1.emprestar(codigo, matricula);
                            System.out.println("Empréstimo realizado");
                        } catch (ItemIndisponivelException | LimiteEmprestimosException | NaoEncontradoException e){
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;
                    }
                    case 4: {
                        System.out.println("Digite o código do item: ");
                        int codigo = sc.nextInt();

                        try {
                            b1.devolver(codigo);
                            System.out.println("Item devolvido: " + codigo);
                        } catch (NaoEncontradoException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;
                    }
                    case 5: {
                        List<ItemAcervo> acervo = b1.getAcervo();
                        for (ItemAcervo item : acervo){
                            System.out.println(item);
                        }
                        break;
                    }
                    case 6: {
                        List<Emprestimo> emprestimos = b1.getEmprestimos();
                        if (!emprestimos.isEmpty()) {
                            for (Emprestimo emprestimo : emprestimos){
                            System.out.println(emprestimo);
                        }
                        } else { System.out.println("Nenhum empréstimo ativo"); }
                        
                        break;
                    }
                    case 0: {
                        System.out.println("Saindo do menu");
                        break;
                    }
                    default: {
                        System.out.println("Opção inválida");
                        break;
                    }
                    
                }
            } catch(InputMismatchException e){
                System.out.println("Digite apenas números");
                sc.nextLine();
                opcao = -1;
            }

        } while (opcao != 0);
   
    }
}
