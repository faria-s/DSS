package dss.buisness.SubPedido;

import java.util.ArrayList;
import java.util.List;


public class Produto {
    private String nome;
    private List<Ingrediente> ingredientes;
    private String opcaoConfecao;
    private int preco;


    public Produto() {
        this.nome = "";
        this.ingredientes = new ArrayList<>();
        this.opcaoConfecao = "";
    }

    public Produto(String nome) {
        this.nome = nome;
        this.ingredientes = new ArrayList<>();
        this.opcaoConfecao = "";
    }

    public Produto(String nome, String opcaoConfecao) {
        this.nome = nome;
        this.ingredientes = new ArrayList<>();
        this.opcaoConfecao = opcaoConfecao;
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

    public int getPreco() {
        return preco;
    }

    public void removeIngrediente(Ingrediente ingrediente) {
        this.ingredientes.remove(ingrediente);
    }
}
