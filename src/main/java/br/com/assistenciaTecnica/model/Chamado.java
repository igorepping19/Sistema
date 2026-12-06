package br.com.assistenciaTecnica.model;
import java.time.LocalDate;

public class Chamado {
    
    private int id;
    private Impressora impressora;
    private Cliente cliente;
    private String defeito;
    private String status;
    private LocalDate dataEncerramento;
    private LocalDate dataAbertura;
    private Usuario tecnico;

    public Chamado() {
    }

    public Chamado(int id, Impressora impressora, Cliente cliente, String defeito, String status, LocalDate dataEncerramento, LocalDate dataAbertura, Usuario tecnico) {

        this.id = id;
        this.impressora = impressora;
        this.cliente = cliente;
        this.defeito = defeito;
        this.status = status;
        this.dataAbertura = dataAbertura;
        this.dataEncerramento = dataEncerramento;
        this.tecnico = tecnico;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Impressora getImpressora() {
        return impressora;
    }

    public void setImpressora(Impressora impressora) {
        this.impressora = impressora;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getDefeito() {
        return defeito;
    }

    public void setDefeito(String defeito) {
        this.defeito = defeito;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public LocalDate getDataEncerramento() {
        return dataEncerramento;
    }

    public void setDataEncerramento(LocalDate dataEncerramento) {
        this.dataEncerramento = dataEncerramento;
    }

    public Usuario getTecnico() {
        return tecnico;
    }

    public void setTecnico(Usuario tecnico) {
        this.tecnico = tecnico;
    }


}
