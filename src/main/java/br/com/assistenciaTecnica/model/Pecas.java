package br.com.assistenciaTecnica.model;
import java.util.List;

public class Pecas {

    private int id;
    private String nome;
    private String descricao;
    private int quantidade;
    private List<SolicitacaoPecas> solicitacoes;

    public Pecas() {

    }

    public Pecas(int id, int quantidade, String nome, String descricao, List<SolicitacaoPecas> solicitacoes) {
        
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.solicitacoes = solicitacoes;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public List<SolicitacaoPecas> getSolicitacoes() {
        return solicitacoes;
    }

    public void setSolicitacao(List<SolicitacaoPecas> solicitacoes) {
        this.solicitacoes = solicitacoes;
    }

}
