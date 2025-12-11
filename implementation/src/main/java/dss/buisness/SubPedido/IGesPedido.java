package dss.buisness.SubPedido;

import java.util.List;

public interface IGesPedido {
    void criarPedido();
    void adicionarProdutoAoPedido(String produto, String opcaoConfecao, int idPedido);
    void adicionarMenuAoPedido(String bebida, String acompanhamento, String menu, int idPedido);
    void adicionarNotaAoPedido(String nota, int idPedido);
    List<String> criaNovasPropostasProduto(String alergenio);
    List<String> criaNovasPropostasMenu(String alergenio);
    Boolean modificarMenu(String menu, int idPedido);
    int pagarPedido(int idPedido);
    void apagarPedido(int idPedido);
}
