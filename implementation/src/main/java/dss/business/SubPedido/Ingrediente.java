package dss.business.SubPedido;

import dss.business.SubTarefa.Tarefa;

public class Ingrediente {
    private String nomeIngrediente;
    private String opcaoConfecao;

    public Ingrediente(String nomeIngrediente, String opcaoConfecao, Tarefa tarefa) {
        this.nomeIngrediente = nomeIngrediente;
        this.opcaoConfecao = opcaoConfecao;
    }

    public Ingrediente(String nomeIngrediente, String opcaoConfecao) {
        this.nomeIngrediente = nomeIngrediente;
        this.opcaoConfecao = opcaoConfecao;
    }

    public Ingrediente(String nomeIngrediente) {
        this.nomeIngrediente = nomeIngrediente;
        this.opcaoConfecao = null;
    }

    public Ingrediente(Ingrediente other) {
        this.nomeIngrediente = other.nomeIngrediente;
        this.opcaoConfecao = other.opcaoConfecao;
    }

    public String getNomeIngrediente() {
        return this.nomeIngrediente;
    }

    public void setNomeIngrediente(String nomeIngrediente) {
        this.nomeIngrediente = nomeIngrediente;
    }

    public String getOpcaoConfecao() {
        return this.opcaoConfecao;
    }

    public void setOpcaoConfecao(String opcaoConfecao) {
        this.opcaoConfecao = opcaoConfecao;
    }

}
