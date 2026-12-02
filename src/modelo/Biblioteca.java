package modelo;

import java.util.ArrayList;
import java.util.List;

import excecoes.CadastroDuplicadoException;
import excecoes.ItemIndisponivelException;
import excecoes.LimiteEmprestimosException;
import excecoes.NaoEncontradoException;

public class Biblioteca {

    private List<ItemAcervo> acervo = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public void novoItem (ItemAcervo item) throws CadastroDuplicadoException{
        for (ItemAcervo i : acervo) {
            if(i.getCodigo() == item.getCodigo()){
                throw new CadastroDuplicadoException("Já existe um item com este código: " + item.getCodigo());
            }
        }

        acervo.add(item);
    }

    public void novoUsuario (Usuario usuario) throws CadastroDuplicadoException{
        for (Usuario u : usuarios) {
            if(u.getMatricula() == usuario.getMatricula()){
                throw new CadastroDuplicadoException("Já existe um usuário com essa matrícula: " + usuario.getMatricula());
            }
        }
        usuarios.add(usuario);
    }

    public ItemAcervo buscarItem (int numCodigo) throws NaoEncontradoException{
        for (ItemAcervo i : acervo){
            if (i.getCodigo() == numCodigo) {
                return i;
            }
        }
        throw new NaoEncontradoException("Item não encontrado");
    }
    public Usuario buscarUsuario (int numMatricula) throws NaoEncontradoException{
        for (Usuario u : usuarios){
            if (u.getMatricula() == numMatricula) {
                return u;
            }
        }
        throw new NaoEncontradoException("Usuário não encontrado");
    }

    public void emprestar(int numCodigo, int numMatricula) throws ItemIndisponivelException, LimiteEmprestimosException, NaoEncontradoException{
        Usuario usuario = buscarUsuario(numMatricula);
        ItemAcervo item = buscarItem(numCodigo);

        if (!item.isDisponivel()) {
            throw new ItemIndisponivelException("O item já está emprestado");
        }

        int quantidade = 0;

        for(Emprestimo e : emprestimos){
            if (e.getUsuario() == usuario) {
                quantidade++;
            }
        }

        if (quantidade >= usuario.getLimite()) {
            throw new LimiteEmprestimosException("Usuário atingiu o limite de empréstimos");
        }

        Emprestimo novo = new Emprestimo(usuario, item);
        emprestimos.add(novo);
        item.emprestar();
    }

    public void devolver(int numCodigo) throws NaoEncontradoException{
        
        for(Emprestimo e : emprestimos){
            if (e.getItemAcervo().getCodigo() == numCodigo){
                e.getItemAcervo().devolver();
                emprestimos.remove(e);
                return;
            }
        }
        throw new NaoEncontradoException("Empréstimo inválido");
    }

    public List<Emprestimo> getEmprestimos(){
        return emprestimos;
    }

    public List<ItemAcervo> getAcervo(){
        return acervo;
    }

    public List<Usuario> getUsuarios(){
        return usuarios;
    }
}
