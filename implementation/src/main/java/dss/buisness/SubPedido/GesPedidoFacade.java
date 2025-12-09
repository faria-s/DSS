package dss.buisness.SubPedido;

import java.util.Map;

public class GesPedidoFacade implements IGesPedido{
    private Pedido pedido;
    private Map<String, OpcoesMenu> opcoesMenu;
    private Map<String, OpcoesProduto> opcoesProduto;

    public GesPedidoFacade(){
        this.pedido = null;
        this.opcoesMenu = null;
        this.opcoesProduto = null;
    }

    public void adicionaProduto(String Produto){

    }

}
