package br.com.assistenciaTecnica.model;
import java.time.LocalDate;
import java.util.List;

public class SolicitacaoPecas {
    
    private int id;
    private List<Pecas> pecas;
    private LocalDate dataPedido;
    private Chamado chamado;
    private Usuario tecnico;

    public SolicitacaoPecas() {
    }

    public SolicitacaoPecas(int id, List<Pecas> pecas, LocalDate dataPedido, Chamado chamado, Usuario tecnico) {

        this.id = id;
        this.pecas = pecas;
        this.dataPedido = dataPedido;
        this.chamado = chamado;
        this.tecnico = tecnico;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Pecas> getPecas() {
        return pecas;
    }

    public void setPecas(List<Pecas> pecas) {
        this.pecas = pecas;
    }

    public LocalDate getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDate dataPedido) {
        this.dataPedido = dataPedido;
    }

    public Chamado getChamado() {
        return chamado;
    }

    public void setChamado(Chamado chamado) {
        this.chamado = chamado;
    }

    public Usuario getTecnico() {
        return tecnico;
    }

    public void setTecnico(Usuario tecnico) {
        this.tecnico = tecnico;
    }

}
