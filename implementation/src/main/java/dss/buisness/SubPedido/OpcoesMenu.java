package dss.buisness.SubPedido;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OpcoesMenu {
    private OpcoesProduto pratoPrincipal;
    private Map<String, OpcoesProduto> batatas;
    private Map<String, OpcoesProduto> bebida;

    public OpcoesMenu(OpcoesProduto pratoPrincipal) {
        this.pratoPrincipal = pratoPrincipal;
        this.batatas = new HashMap<String, OpcoesProduto>();
        this.bebida = new HashMap<String, OpcoesProduto>();
    }

    public OpcoesMenu(OpcoesProduto pratoPrincipal, Map<String, OpcoesProduto> batatas, Map<String, OpcoesProduto> bebida) {
        this.pratoPrincipal = pratoPrincipal;
        this.batatas = batatas;
        this.bebida = bebida;
    }

    public void addOpcoesBatata(String nomeProduto, OpcoesProduto opcoesProduto) {
        this.batatas.put(nomeProduto, opcoesProduto);
    }

    public void addOpcoesBebida(String nomeProduto, OpcoesProduto opcoesProduto) {
        this.bebida.put(nomeProduto, opcoesProduto);
    }

    public boolean contemAlergenio(String alergenio){
        if (pratoPrincipal != null && pratoPrincipal.contemAlergenio(alergenio)) return true;

        for (OpcoesProduto produto : batatas.values()) {
            if (produto != null && produto.contemAlergenio(alergenio)) {
                return true;
            }
        }

        for (OpcoesProduto produto : bebida.values()) {
            if (produto != null && produto.contemAlergenio(alergenio)) {
                return true;
            }
        }
        return false;
    }

    public void removeOpcaoBatatas(String opcaoProduto) {
        this.batatas.remove(opcaoProduto);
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

    public List<OpcoesProduto> getBatatas() {
        return new ArrayList<>(this.batatas.values());
    }

    public void setBatatas(Map<String, OpcoesProduto> batatas) {
        this.batatas = batatas;
    }

    public List<OpcoesProduto> getBebida() {
        return new ArrayList<>(this.bebida.values());
    }

    public void setBebida(Map<String, OpcoesProduto> bebida) {
        this.bebida = bebida;
    }


}
