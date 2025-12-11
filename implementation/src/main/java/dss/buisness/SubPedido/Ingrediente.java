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
}
