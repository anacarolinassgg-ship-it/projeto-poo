package modelo;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<ItemAcervo> acervo = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public void novoItem (ItemAcervo item){
        acervo.add(item);
    }

    public void novoUsuario (Usuario usuario){
        usuarios.add(usuario);
    }

    public ItemAcervo buscarItem (int numCodigo){
        for (ItemAcervo i : acervo){
            if (i.getCodigo() == numCodigo) {
                return i;
            }
        }
        return null;
    }
    public Usuario buscarUsuario (int numMatricula){
        for (Usuario u : usuarios){
            if (u.getMatricula() == numMatricula) {
                return u;
            }
        }
        return null;
    }

    public void emprestar(int numCodigo, int numMatricula){
        Usuario usuario = buscarUsuario(numMatricula);
        ItemAcervo item = buscarItem(numCodigo);

        if (!item.isDisponivel()) {
            return;
        }

        int quantidade = 0;

        for(Emprestimo e : emprestimos){
            if (e.getUsuario() == usuario) {
                quantidade++;
            }
        }

        if (quantidade >= usuario.getLimite()) {
            return;
        }

        Emprestimo novo = new Emprestimo(usuario, item);
        emprestimos.add(novo);
        item.emprestar();
    }

    public List<Emprestimo> getEmprestimos(){
        return emprestimos;
    }

    public void devolver(int numCodigo){
        
        for(Emprestimo e : emprestimos){
            if (e.getItemAcervo().getCodigo() == numCodigo){
                e.getItemAcervo().devolver();
                emprestimos.remove(e);
                return;
            }
        }
    }
}
