package modelo;

import java.time.LocalDate;

public class Emprestimo {
    private Usuario usuario;
    private ItemAcervo item;
    private LocalDate dataRetirada;
    private LocalDate dataDevolucao;

    public Emprestimo (Usuario usuario, ItemAcervo item) {
        this.usuario = usuario;
        this.item = item;
        this.dataRetirada = LocalDate.now();
        this.dataDevolucao = dataRetirada.plusDays(item.prazoDias());
    }

    public Usuario getUsuario(){
        return usuario;
    }

    public ItemAcervo getItemAcervo(){
        return item;
    }

    public LocalDate getDataRetirada(){
        return dataRetirada;
    }

    public LocalDate getDataDevolucao(){
        return dataDevolucao;
    }

    @Override 
    public String toString(){
        String retiradatxt = "Data de retirada: " + dataRetirada;
        String devolucaotxt = "Data de devolução: " + dataDevolucao; 
        return item.getTitulo() + "\n" + usuario.getNome() + "\n" + retiradatxt + "\n" + devolucaotxt;  
    }
}
