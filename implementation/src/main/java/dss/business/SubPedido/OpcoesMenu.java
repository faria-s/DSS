package dss.business.SubPedido;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OpcoesMenu {
    private OpcoesProduto pratoPrincipal;
    private Map<String, OpcoesProduto> acompanhamento;
    private Map<String, OpcoesProduto> bebida;

    public OpcoesMenu(OpcoesProduto pratoPrincipal) {
        this.pratoPrincipal = pratoPrincipal;
        this.acompanhamento = new HashMap<String, OpcoesProduto>();
        this.bebida = new HashMap<String, OpcoesProduto>();
    }

    public OpcoesMenu(OpcoesProduto pratoPrincipal, Map<String, OpcoesProduto> acompanhamento,
            Map<String, OpcoesProduto> bebida) {
        this.pratoPrincipal = pratoPrincipal;
        this.acompanhamento = acompanhamento;
        this.bebida = bebida;
    }

    public void addOpcoesAcompanhamento(String nomeProduto, OpcoesProduto opcoesProduto) {
        this.acompanhamento.put(nomeProduto, opcoesProduto);
    }

    public void addOpcoesBebida(String nomeProduto, OpcoesProduto opcoesProduto) {
        this.bebida.put(nomeProduto, opcoesProduto);
    }

    public boolean contemAlergenio(List<String> alergenio) {
        if (pratoPrincipal != null && pratoPrincipal.contemAlergenico(alergenio))
            return true;

        for (OpcoesProduto produto : acompanhamento.values()) {
            if (produto != null && produto.contemAlergenico(alergenio)) {
                return true;
            }
        }

        for (OpcoesProduto produto : bebida.values()) {
            if (produto != null && produto.contemAlergenico(alergenio)) {
                return true;
            }
        }
        return false;
    }

    public void removeOpcaoAcompanhamento(String opcaoProduto) {
        this.acompanhamento.remove(opcaoProduto);
    }

    public void removeOpcaoBebida(String opcaoProduto) {
        this.bebida.remove(opcaoProduto);
    }

    public OpcoesProduto getPratoPrincipal() {
        return pratoPrincipal;
    }

    public void setPratoPrincipal(OpcoesProduto pratoPrincipal) {
        this.pratoPrincipal = pratoPrincipal;
    }

    public List<String> getAcompanhamentos() {
        return new ArrayList<>(this.acompanhamento.keySet());
    }

    public void setAcompanhamento(Map<String, OpcoesProduto> acompanhamento) {
        this.acompanhamento = acompanhamento;
    }

    public List<String> getBebidas() {
        return new ArrayList<>(this.bebida.keySet());
    }

    public void setBebida(Map<String, OpcoesProduto> bebida) {
        this.bebida = bebida;
    }

}
