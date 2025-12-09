package dss.buisness;

import dss.buisness.SubEstatisticas.GesEstatisticasFacade;
import dss.buisness.SubEstatisticas.IGesEstatisticas;
import dss.buisness.SubPedido.GesPedidoFacade;
import dss.buisness.SubPedido.IGesPedido;
import dss.buisness.SubTarefa.GesTarefaFacade;
import dss.buisness.SubTarefa.IGesTarefa;

import java.util.List;

public class LNFacade implements ILNFacade{
    private IGesPedido        ssPedidos;
    private IGesEstatisticas ssEstatisticas;
    private IGesTarefa      ssTarefas;

    public LNFacade() {
        this.ssPedidos      = new GesPedidoFacade();
        this.ssEstatisticas = new GesEstatisticasFacade();
        this.ssTarefas      = new GesTarefaFacade();
    }

    public boolean criarPedido() {
        return this.ssPedidos.criarPedido();
    }

    public Boolean adicionarProdutoAoPedido(String produto, int quantidade, int idPedido) {
        return this.ssPedidos.adicionarProdutoAoPedido(produto, quantidade, idPedido);
    }

    public List<String> criaNovasPropostasAlergenio(String alergenio) {
        return this.ssPedidos.criaNovasPropostasAlergenio(alergenio);
    }

    public Boolean adicionarOpcaoConfecaoProduto(String produto) {
        return this.ssPedidos.adicionarOpcaoConfecaoProduto(produto);
    }

    public Boolean adicionarMenuAoPedido(String bebida, String acompanhamento, String menu, int idPedido) {
        return this.ssPedidos.adicionarMenuAoPedido(bebida, acompanhamento, menu, idPedido);
    }

    public Boolean adicionarNotaAoPedido(String nota, int idPedido) {
        return this.ssPedidos.adicionarNotaAoPedido(nota, idPedido);
    }

    public Boolean modificarMenu(String menu, int idPedido) {
        return this.ssPedidos.modificarMenu(menu, idPedido);
    }

    public Boolean apagarPedido(int idPedido) {
        return this.ssPedidos.apagarPedido(idPedido);
    }

    public Boolean realizaPedido(int idPedido) {
        return this.ssPedidos.realizaPedido(idPedido);
    }





    public List<String> listaTarefasPorPostos(int idPosto) {
        return this.ssTarefas.listaTarefasPorPostos(idPosto);
    }

    public boolean realizarTarefa(int idPosto, int idTarefa) {
        return this.ssTarefas.realizarTarefa(idPosto, idTarefa);
    }

    public boolean concluirTarefa(int idPosto, int idTarefa) {
        return this.ssTarefas.concluirTarefa(idPosto, idTarefa);
    }

    public boolean adiarTarefa(int idPosto, int idTarefa) {
        return this.ssTarefas.adiarTarefa(idPosto, idTarefa);
    }

    public boolean pedirIngrediente(int idPostos) {
        return this.ssTarefas.pedirIngrediente(idPostos);
    }




    public List<String> calculaEstatisticas(){
        return this.ssEstatisticas.calculaEstatisticas();
    }

    public boolean autenticaAdministrador(String Admin, String password){
        return this.ssEstatisticas.autenticaAdministrador(Admin,password);
    }

    public String enviaMensagem(String mensagem, String admin){
        return this.ssEstatisticas.enviaMensagem(mensagem,admin);
    }

}
