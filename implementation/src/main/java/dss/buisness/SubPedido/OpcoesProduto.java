package dss.buisness.SubPedido;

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

    public List<String> getIngredientesDisponiveis() {
        return this.ingredientesDisponiveis.stream()
                .map(oi -> oi.getIngrediente().getNomeIngrediente())
                .toList();    }

    public void setIngredientesDisponiveis(List<OpcoesIngrediente> ingredientesDisponiveis) {
        this.ingredientesDisponiveis = ingredientesDisponiveis;
    }

    public void addOpcaoConfecao(OpcoesIngrediente ingrediente) {
        this.ingredientesDisponiveis.add(ingrediente);
    }

    public void removeOpcaoConfecao(OpcoesIngrediente ingrediente) {
        this.ingredientesDisponiveis.remove(ingrediente);
    }

    public boolean contemAlergenio(String alergenio){
        for(OpcoesIngrediente ingrediente : ingredientesDisponiveis){

            if(ingrediente.getIngrediente().contemAlergenico(alergenio)){
               return true;
            }
        }
        return false;
    }

}
