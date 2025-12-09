package dss.buisness.SubPedido;

import java.util.List;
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
    public boolean criarPedido(){

    }
    public Boolean adicionarProdutoAoPedido(String produto, int quantidade, int idPedido){

    }
    public List<String> criaNovasPropostasAlergenio(String alergenio){

    }
    public Boolean adicionarOpcaoConfecaoProduto(String produto){

    }
    public Boolean adicionarMenuAoPedido(String bebida, String acompanhamento, String menu, int idPedido){

    }
    public Boolean adicionarNotaAoPedido(String nota, int idPedido){

    }
    public Boolean modificarMenu(String menu, int idPedido){

    }
    public Boolean apagarPedido(int idPedido){

    }
    public Boolean realizaPedido(int idPedido){

    }
}
