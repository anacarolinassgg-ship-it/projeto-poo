package app;

import java.util.ArrayList;
import java.util.List;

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

        //System.out.println(TipoUsuario.PROFESSOR.getLimiteEmprestimos());

        b1.novoUsuario(new Usuario(202601, "Davi Brito",TipoUsuario.PROFESSOR));
        b1.novoUsuario(new Usuario(202602, "Maria Joaquina", TipoUsuario.ALUNO));
        b1.novoUsuario(new Usuario(202603, "Ivan", TipoUsuario.PROFESSOR));

        //System.out.println(b1.buscarItem(3));
        //System.out.println(b1.buscarUsuario(202602));
        //System.out.println(b1.buscarItem(4));

        try{
            b1.emprestar(1,202601);
            b1.devolver(1);
            b1.emprestar(1, 202602);
            b1.emprestar(1, 202601);
        } catch (ItemIndisponivelException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (LimiteEmprestimosException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (NaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println(b1.getEmprestimos());
 

    }
}
