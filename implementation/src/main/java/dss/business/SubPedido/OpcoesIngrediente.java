package dss.business.SubPedido;

import java.util.ArrayList;
import java.util.List;

public class OpcoesIngrediente {
    private String ingredienteNome;
    private List<String> opcaoConfecao;

    public OpcoesIngrediente(String ingredienteNome) {
        this.ingredienteNome = ingredienteNome;
        this.opcaoConfecao = new ArrayList<String>();
    }

    public OpcoesIngrediente(String ingredienteNome, List<String> opcoesConfecao) {
        this.ingredienteNome = ingredienteNome;
        this.opcaoConfecao = opcoesConfecao;
    }

    public void addOpcaoConfecao(String opcaoConfecao) {
        this.opcaoConfecao.add(opcaoConfecao);
    }

    public void removeOpcaoConfecao(String opcaoConfecao) {
        this.opcaoConfecao.remove(opcaoConfecao);
    }

    public String getIngredienteNome() {
        return ingredienteNome;
    }

    public List<String> getOpcoesConfecao() {
        return this.opcaoConfecao;
    }

    public String getConfecaoDefault() {
        if (opcaoConfecao == null || opcaoConfecao.isEmpty()) {
            return "Default";
        }
        return opcaoConfecao.get(0);
    }

}
