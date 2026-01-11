package dss.business.SubPedido;

import java.util.List;

public class OpcoesProduto {
    private String nomeProduto;
    private float preco;
    private List<OpcoesIngrediente> ingredientesDisponiveis;
    private List<String> alergenicos;

    public OpcoesProduto(String nomeProduto, float preco, List<OpcoesIngrediente> ingredientesDisponiveis) {
        this.nomeProduto = nomeProduto;
        this.preco = preco;
        this.ingredientesDisponiveis = ingredientesDisponiveis;
    }

    public String getNomeProduto() {
        return this.nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public List<String> getIngredientesDisponiveis() {
        return this.ingredientesDisponiveis.stream()
                .map(oi -> oi.getIngredienteNome())
                .toList();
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

    public float getPreco() {
        return this.preco;
    }

    public boolean contemAlergenico(List<String> alergenicosList) {
        if (alergenicos == null || alergenicosList == null) {
            return false;
        }

        for (String alerg : alergenicosList) {
            if (alergenicos.contains(alerg)) {
                return true;
            }
        }

        return false;
    }
}
