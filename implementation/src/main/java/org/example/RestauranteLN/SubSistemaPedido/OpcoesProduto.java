package org.example.RestauranteLN.SubSistemaPedido;

import java.util.ArrayList;
import java.util.List;

public class OpcoesProduto {
    private String nomeProduto;
    private List<OpcoesIngrediente> ingredientesDisponiveis;

    public OpcoesProduto(String nomeProduto, List<OpcoesIngrediente> ingredientesDisponiveis) {
        this.nomeProduto = nomeProduto;
        this.ingredientesDisponiveis = ingredientesDisponiveis;
    }

    public String getNomeProduto() {
        return this.nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    // clone (shallow copy)
    public List<OpcoesIngrediente> getIngredientesDisponiveis() {
        return new ArrayList<>(this.ingredientesDisponiveis);
    }

    public void setIngredientesDisponiveis(List<OpcoesIngrediente> ingredientesDisponiveis) {
        this.ingredientesDisponiveis = ingredientesDisponiveis;
    }

    public void addOpcaoConfecao(OpcoesIngrediente ingrediente) {
        this.ingredientesDisponiveis.add(ingrediente);
    }

    public void removeOpcaoConfecao(OpcoesIngrediente ingrediente) {
        this.ingredientesDisponiveis.remove(ingrediente);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        OpcoesProduto other = (OpcoesProduto) obj;

        return nomeProduto != null ? nomeProduto.equals(other.nomeProduto) : other.nomeProduto == null;
    }
}
