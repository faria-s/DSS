package dss.buisness.SubPedido;

import java.util.List;

public interface IGesPedido {
    public boolean criarPedido();
    public Boolean adicionarProdutoAoPedido(String produto, int quantidade, int idPedido);
    public List<String> criaNovasPropostasAlergenio(String alergenio);
    public Boolean adicionarOpcaoConfecaoProduto(String produto);
    public Boolean adicionarMenuAoPedido(String bebida, String acompanhamento, String menu, int idPedido);
    public Boolean adicionarNotaAoPedido(String nota, int idPedido);
    public Boolean modificarMenu(String menu, int idPedido);
    public Boolean apagarPedido(int idPedido);
    public Boolean realizaPedido(int idPedido);
}
