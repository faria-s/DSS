package dss.buisness.SubPedido;

import java.util.List;

public class Ingrediente {
    private String nomeIngrediente;
    private String opcaoConfecao;
    private List<String> listaAlergenicos;

    public Ingrediente(String nomeIngrediente, String opcaoConfecao, List<String> listaAlergenicos) {
        this.nomeIngrediente = nomeIngrediente;
        this.opcaoConfecao = opcaoConfecao;
        this.listaAlergenicos = listaAlergenicos;
    }

    /**
     * Construtor sem opção de confeção (definida pelo cliente no pedido).
     */
    public Ingrediente(String nomeIngrediente, List<String> listaAlergenicos) {
        this.nomeIngrediente = nomeIngrediente;
        this.opcaoConfecao = null;
        this.listaAlergenicos = listaAlergenicos;
    }

    public Ingrediente(Ingrediente other) {
        this.nomeIngrediente = other.nomeIngrediente;
        this.opcaoConfecao = other.opcaoConfecao;
        this.listaAlergenicos = other.listaAlergenicos != null ? new java.util.ArrayList<>(other.listaAlergenicos)
                : null;
    }

    public String getNomeIngrediente() {
        return this.nomeIngrediente;
    }

    public Boolean contemAlergenico(String alergenio) {
        return this.listaAlergenicos.contains(alergenio);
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

    public List<String> getListaAlergenicos() {
        return this.listaAlergenicos;
    }
}
