package dss.business.SubPedido;

import dss.business.SubTarefa.OpcoesTarefa;

import java.util.ArrayList;
import java.util.List;

public class OpcoesIngrediente {
    private Ingrediente ingrediente;
    private List<String> opcaoConfecao;
    private List<OpcoesTarefa> opcoesTarefa;

    public OpcoesIngrediente(Ingrediente ingrediente) {
        this.ingrediente = ingrediente;
        this.opcaoConfecao = new ArrayList<String>();
    }

    public OpcoesIngrediente(Ingrediente ingrediente, List<String> opcoesConfecao) {
        this.ingrediente = ingrediente;
        this.opcaoConfecao = opcoesConfecao;
    }

    public void addOpcaoConfecao(String opcaoConfecao) {
        this.opcaoConfecao.add(opcaoConfecao);
    }

    public void removeOpcaoConfecao(String opcaoConfecao) {
        this.opcaoConfecao.remove(opcaoConfecao);
    }

    public Ingrediente getIngrediente() {
        return ingrediente;
    }

    public List<String> getOpcoesConfecao(){ return this.opcaoConfecao; }

    public String getConfecaoDefault() {
        if (opcaoConfecao == null || opcaoConfecao.isEmpty()) {
            return "Default";
        }
        return opcaoConfecao.get(0);
    }

}

