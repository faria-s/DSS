package dss.business.SubPedido;

import dss.data.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class GesPedidoFacade implements IGesPedido {

    /*
     * =======================
     * DAOs
     * =======================
     */
    private final PedidoDAO pedidoDAO;
    private final OpcoesMenuDAO opcoesMenuDAO;
    private final OpcoesProdutoDAO opcoesProdutoDAO;
    private final OpcoesIngredienteDAO opcoesIngredienteDAO;

    private int idPedido;
    private Pedido pedidoAtual = null;

    public GesPedidoFacade() {
        this.pedidoDAO = new PedidoDAO();
        this.opcoesMenuDAO = new OpcoesMenuDAO();
        this.opcoesProdutoDAO = new OpcoesProdutoDAO();
        this.opcoesIngredienteDAO = new OpcoesIngredienteDAO();

        try {
            this.idPedido = calcularProximoId();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter prox id pedido", e);
        }
    }

    /**
     * Obtém o preço de um produto pelo nome.
     */
    private int getPreco(String produtoNome) throws Exception {
        try (java.sql.PreparedStatement stm = dss.data.Conexao.conexao.prepareStatement(
                "SELECT preco FROM produto WHERE nome = ?")) {
            stm.setString(1, produtoNome);
            java.sql.ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                return rs.getInt("preco");
            }
            return 0;
        }
    }

    /*
     * =======================
     * MENUS
     * =======================
     */

    public int criarMenu() {

        if (this.pedidoAtual == null) {
            criarPedido();
        }

        return this.pedidoAtual.criaAdicionaMenu();
    }

    @Override
    public List<String> getMenusDisponiveis() {
        try {
            return opcoesMenuDAO.keySet();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter menus disponíveis", e);
        }
    }

    @Override
    public List<String> getAcompanhamentoDisponiveis(String menu) {
        try {
            OpcoesMenu om = opcoesMenuDAO.get(menu);
            return om.getAcompanhamentos();
        } catch (Exception e) {
            throw new IllegalArgumentException("Menu inexistente: " + menu, e);
        }
    }

    @Override
    public List<String> getBebidasDisponiveis(String menu) {
        try {
            OpcoesMenu om = opcoesMenuDAO.get(menu);
            return om.getBebidas();
        } catch (Exception e) {
            throw new IllegalArgumentException("Bebida inexistente: " + menu, e);
        }
    }

    /*
     * =======================
     * PRODUTOS
     * =======================
     */

    @Override
    public String getConfecaoDefault(String ingrediente) {
        try {
            return opcoesIngredienteDAO
                    .get(ingrediente)
                    .getConfecaoDefault();
        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "Erro ao obter confeção default do ingrediente: " + ingrediente, e);
        }
    }

    @Override
    public List<String> getProdutosDisponiveis() {
        try {
            return opcoesProdutoDAO.keySet();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter produtos disponíveis", e);
        }
    }

    @Override
    public List<String> getIngredientesDisponiveis(String produto) {
        try {
            OpcoesProduto op = opcoesProdutoDAO.get(produto);
            return op.getIngredientesDisponiveis();
        } catch (Exception e) {
            throw new IllegalArgumentException("Produto inexistente: " + produto, e);
        }
    }

    @Override
    public List<String> getOpcoesConfecaoDisponiveis(String ingrediente) {
        try {
            OpcoesIngrediente oi = opcoesIngredienteDAO.get(ingrediente);
            return oi.getOpcoesConfecao();

        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "Erro ao obter opções de confeção para ingrediente: " + ingrediente, e);
        }
    }

    /*
     * =======================
     * PEDIDOS
     * =======================
     */

    public boolean criarPedido() {
        this.pedidoAtual = new Pedido(idPedido);
        try {
            this.idPedido = calcularProximoId();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter prox id pedido", e);
        }
        return this.pedidoAtual != null;
    }

    /**
     * Calcula o próximo ID disponível usando keySet (interface Map).
     */
    private int calcularProximoId() throws Exception {
        List<Integer> ids = pedidoDAO.keySet();
        if (ids.isEmpty()) {
            return 1;
        }
        return Collections.max(ids) + 1;
    }

    @Override
    public void adicionarProdutoAoPedido(String produto, Map<String, String> ingredientes) {
        try {
            if (this.pedidoAtual == null) {
                criarPedido();
            }

            int preco = getPreco(produto);
            Produto produtoAtual = new Produto(produto, ingredientes, preco);
            this.pedidoAtual.addProduto(produtoAtual);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao adicionar produto ao pedido", e);
        }
    }

    @Override
    public void adicionarPratoPrincipalMenu(String produto,
            Map<String, String> ingredientes,
            int idMenu) {
        try {
            if (this.pedidoAtual == null) {
                criarPedido();
            }

            int preco = getPreco(produto);
            Produto produtoAtual = new Produto(produto, ingredientes, preco);
            this.pedidoAtual.addPratoPrincipal(idMenu, produtoAtual);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao adicionar pratoPricipal ao menu", e);
        }
    }

    @Override
    public void adicionarAcompanhamentoMenu(String produto, Map<String, String> ingredientes, int idMenu) {
        try {
            if (this.pedidoAtual == null) {
                criarPedido();
            }

            int preco = getPreco(produto);
            Produto produtoAtual = new Produto(produto, ingredientes, preco);
            this.pedidoAtual.addAcompanhamento(idMenu, produtoAtual);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao adicionar produto ao menu", e);
        }
    }

    @Override
    public void adicionarBebidaMenu(String produto, Map<String, String> ingredientes, int idMenu) {
        try {
            if (this.pedidoAtual == null) {
                criarPedido();
            }

            int preco = getPreco(produto);
            Produto produtoAtual = new Produto(produto, ingredientes, preco);
            this.pedidoAtual.addBebida(idMenu, produtoAtual);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao adicionar ao menu", e);
        }

    }

    @Override
    public void adicionarMenuAoPedidoDAO(String bebida, String acompanhamento, String menu, int idPedido) {
        try {
            // Get the pedido
            Pedido pedido = pedidoDAO.get(idPedido);

            // Add products to the pedido object
            pedido.addProduto(new Produto(menu, null, getPreco(menu)));
            pedido.addProduto(new Produto(bebida, null, getPreco(bebida)));
            pedido.addProduto(new Produto(acompanhamento, null, getPreco(acompanhamento)));

            // Save the updated pedido
            pedidoDAO.put(idPedido, pedido);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao adicionar menu ao pedido", e);
        }
    }

    @Override
    public void adicionarNotaAoPedido(String nota) {
        try {
            this.pedidoAtual.setNota(nota);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao adicionar nota ao pedido", e);
        }
    }

    @Override
    public int pagarPedido(int idPedido) {
        try {
            Pedido p = pedidoDAO.get(idPedido);
            return p.ValorTotal();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao pagar pedido", e);
        }
    }

    @Override
    public void apagarPedido(int idPedido) {
        try {
            pedidoDAO.remove(idPedido);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao apagar pedido", e);
        }
    }

    @Override
    public void defineEntrega(String entrega) {
        try {
            this.pedidoAtual.setEntrega(entrega);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao definir método entrega", e);
        }
    }

    /*
     * =======================
     * SUGESTÕES (ALERGÉNIOS)
     * =======================
     */

    @Override
    public List<String> criaNovasPropostasMenu(List<String> alergenio) {
        try {
            List<String> propostas = new ArrayList<>();
            for (String menu : opcoesMenuDAO.keySet()) {
                OpcoesMenu om = opcoesMenuDAO.get(menu);
                if (!om.contemAlergenio(alergenio)) {
                    propostas.add(menu);
                }
            }
            return propostas;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criar propostas de menu", e);
        }
    }

    @Override
    public List<String> criaNovasPropostasProduto(List<String> alergenio) {
        try {
            List<String> propostas = new ArrayList<>();
            for (String prod : opcoesProdutoDAO.keySet()) {
                OpcoesProduto op = opcoesProdutoDAO.get(prod);
                if (!op.contemAlergenico(alergenio)) {
                    propostas.add(prod);
                }
            }
            return propostas;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criar propostas de produto", e);
        }
    }

    @Override
    public Boolean modificarMenu(String menu, int idPedido) {
        return true;
    }

    @Override
    public float getTotalPagar() {
        return this.pedidoAtual.calcularTotal();
    }

    @Override
    public String getTalao() {
        return this.pedidoAtual.toString();
    }

    @Override
    public Pedido submetePedido() {
        try {
            // Define hora de início se não estiver definida (lógica de negócio)
            if (this.pedidoAtual.getHoraInicio() == null) {
                this.pedidoAtual.setHoraInicio(java.time.LocalDateTime.now());
            }

            pedidoDAO.put(this.pedidoAtual.getId(), this.pedidoAtual);
            Pedido pedido = this.pedidoAtual;
            this.pedidoAtual = null;
            return pedido;
        } catch (Exception e) {
            throw new RuntimeException("Erro a submeter Pedido", e);
        }
    }

}
