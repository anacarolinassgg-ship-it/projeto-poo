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

}
