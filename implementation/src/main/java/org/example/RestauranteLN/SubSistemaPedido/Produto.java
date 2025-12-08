package org.example.RestauranteLN.SubSistemaPedido;

import java.util.ArrayList;
import java.util.List;


public class Produto {
    private List<Ingrediente> ingredientes;

    public Produto() {
        this.ingredientes = new ArrayList<>();
    }

    public Produto(List<Ingrediente> ingredientes) {
        this.ingredientes = ingredientes;
    }

    public List<Ingrediente> getIngredientes() {
        return new ArrayList<>(ingredientes);
    }

    public void setIngredientes(List<Ingrediente> ingredientes) {
        this.ingredientes = ingredientes;
    }

    public void addIngrediente(Ingrediente ingrediente) {
        this.ingredientes.add(ingrediente);
    }

    public void removeIngrediente(Ingrediente ingrediente) {
        this.ingredientes.remove(ingrediente);
    }
}
