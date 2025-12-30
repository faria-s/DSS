package dss.buisness.SubPedido;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class Produto {
    private String nome;
    private List<Ingrediente> ingredientes;
    private String opcaoConfecao;
    private float preco;


    public Produto() {
        this.nome = "";
    }

    public Produto(String nome) {
        this.nome = nome;
    }

    public Produto(String nome, Map<String, String> novosIngredientes, float preco) {
        this.nome = nome;
        this.ingredientes = new ArrayList<>();

        if (novosIngredientes != null && !novosIngredientes.isEmpty()) {
            for (Map.Entry<String, String> entry : novosIngredientes.entrySet()) {
                Ingrediente novoIngrediente = new Ingrediente(
                        entry.getKey(),
                        entry.getValue(),
                        null
                );
                this.ingredientes.add(novoIngrediente);
            }
        } else {
            this.ingredientes.add(new Ingrediente("Sem Ingredientes", "Padrão", null));
        }

        this.preco = preco;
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

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public void removeIngrediente(Ingrediente ingrediente) {
        this.ingredientes.remove(ingrediente);
    }

    public String getNome(){
        return this.nome;
    }
}
