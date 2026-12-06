package br.com.assistenciaTecnica.model;
import java.time.LocalDate;

public class Manutencao {
    
    private int id;
    private Usuario tecnico;
    private LocalDate dataInicio;
    private LocalDate dataFinal;
    private String descricao;
    private Boolean pecas;
    private Chamado chamado;

    public Manutencao() {
    }

    public Manutencao(int id, Usuario tecnico, LocalDate dataInicio, LocalDate dataFinal, String descricao, Boolean pecas, Chamado chamado) {

        this.id = id;
        this.tecnico = tecnico;
        this.dataInicio = dataInicio;
        this.dataFinal = dataFinal;
        this.descricao = descricao;
        this.pecas = pecas;
        this.chamado = chamado;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Usuario getTecnico() {
        return tecnico;
    }

    public void setTecnico(Usuario tecnico) {
        this.tecnico = tecnico;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFinal() {
        return dataFinal;
    }

    public void setDataFinal(LocalDate dataFinal) {
        this.dataFinal = dataFinal;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Boolean getPecas() {
        return pecas;
    }

    public void setPecas(Boolean pecas) {
        this.pecas = pecas;
    }

    public Chamado getChamado() {
        return chamado;
    }

    public void setChamado( Chamado chamado) {
        this.chamado = chamado;
    }
}

