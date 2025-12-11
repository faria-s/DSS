package dss.buisness.SubPedido;

import java.util.List;
import java.util.Map;

public class GesPedidoFacade implements IGesPedido{
    private Map<Integer, Pedido> pedidos;
    private int  numeroPedidos = 0;
    private Map<String, OpcoesMenu> opcoesMenu;
    private Map<String, OpcoesProduto> opcoesProduto;

    public GesPedidoFacade(){
        this.pedidos = null;
        this.opcoesMenu = null;
        this.opcoesProduto = null;
    }

    public int gerarIdPedido(){
        this.numeroPedidos += 1;
        return this.numeroPedidos;
    }
    public void criarPedido(){
        int id = gerarIdPedido();
        this.pedidos.put(id, new Pedido(id));
    }

    public void adicionarProdutoAoPedido(String produto, String opcaoConfecao, int idPedido){
        Produto novoProduto = new Produto(produto, opcaoConfecao);
        this.pedidos.get(idPedido).addProduto(novoProduto);
    }

    public List<String> criaNovasPropostasMenu(String alergenio){
        List<String> propostas = null;
        for(OpcoesMenu op: opcoesMenu.values()){
            if (!op.contemAlergenio(alergenio)){
                propostas.add(op.getPratoPrincipal().getNomeProduto());
            }

        }
        return null;
    }

    public List<String> criaNovasPropostasProduto(String alergenio){
        List<String> propostas = null;
        for(OpcoesProduto op: opcoesProduto.values()){
            if (!op.contemAlergenio(alergenio)){
                propostas.add(op.getNomeProduto());
            }
        }
        return null;
    }

    public void adicionarMenuAoPedido(String bebida, String acompanhamento, String menu, int idPedido){
        Produto pratoPrincipal = new Produto(menu);
        Produto bebidaMenu = new Produto(bebida);
        Produto acompanhamentoMenu = new Produto(acompanhamento);
        Menu novoMenu = new Menu(pratoPrincipal, bebidaMenu, acompanhamentoMenu);
        this.pedidos.get(idPedido).addMenu(novoMenu);
    }
    public void adicionarNotaAoPedido(String nota, int idPedido){
        Pedido pedido = this.pedidos.get(idPedido);
        pedido.setNota(nota);
    }
    public Boolean modificarMenu(String menu, int idPedido){
        return true;
    }

    public int pagarPedido(int idPedido){
        Pedido pedido = this.pedidos.get(idPedido);
        return pedido.ValorTotal();
    }

    public void apagarPedido(int idPedido){
        this.pedidos.remove(idPedido);
    }
}
