package org.example.RestauranteLN.SubSistemaPedido;

import java.util.ArrayList;
import java.util.List;

public class OpcoesIngrediente {
    private String nomeIngrediente;
    private List<String> opcaoConfecao;

    public OpcoesIngrediente(String nomeIngrediente) {
        this.nomeIngrediente = nomeIngrediente;
        this.opcaoConfecao = new ArrayList<String>();
    }

    public OpcoesIngrediente(String nomeIngrediente, List<String> opcoesConfecao) {
        this.nomeIngrediente = nomeIngrediente;
        this.opcaoConfecao = opcoesConfecao;
    }

    public void addOpcaoConfecao(String opcaoConfecao) {
        this.opcaoConfecao.add(opcaoConfecao);
    }

    public void removeOpcaoConfecao(String opcaoConfecao) {
        this.opcaoConfecao.remove(opcaoConfecao);
    }

    // Getters and Setters
    public String getNomeIngrediente() {
        return this.nomeIngrediente;
    }

    public void setNomeIngrediente(String nomeIngrediente) {
        this.nomeIngrediente = nomeIngrediente;
    }

    public List<String> getOpcaoConfecao() {
        return new ArrayList<>(this.opcaoConfecao);
    }

    public void setOpcaoConfecao(List<String> opcaoConfecao) {
        this.opcaoConfecao = opcaoConfecao;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        OpcoesIngrediente other = (OpcoesIngrediente) obj;

        return nomeIngrediente != null ? nomeIngrediente.equals(other.nomeIngrediente) : other.nomeIngrediente == null;
    }

}

