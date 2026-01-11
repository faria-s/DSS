package dss.business.SubTarefa;

import dss.business.SubPedido.Ingrediente;
import dss.business.SubPedido.Pedido;

public class Tarefa {

    private int id;

    private String descricao;
    private int duracao; // segundos
    private String tipoPosto;

    private Ingrediente ingrediente;
    private Pedido pedido;

    private EstadoTarefa estado;
    private boolean isUltima;

    public boolean isConcluida() {
        return estado == EstadoTarefa.CONCLUIDA;
    }

    public EstadoTarefa getEstado() {
        return estado;
    }

    public void setEstado(EstadoTarefa estado) {
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Tarefa(int duracao, String descricao, String idPosto, Ingrediente ingrediente, Pedido Pedido,
            EstadoTarefa estado, boolean isUltima) {
        this.duracao = duracao;
        this.descricao = descricao;
        this.tipoPosto = idPosto;
        this.isUltima = false;
        this.ingrediente = ingrediente;
        this.pedido = Pedido;
        this.estado = estado;
        this.isUltima = isUltima;
    }

    public Tarefa(String descricao, int duracao, String tipoPosto, boolean ultima, Pedido pedido) {
        this.duracao = duracao;
        this.descricao = descricao;
        this.tipoPosto = tipoPosto;
        this.isUltima = ultima;
        this.ingrediente = null;
        this.pedido = pedido;

    }

    public Tarefa(Tarefa other) {
        this.duracao = other.duracao;
        this.descricao = other.descricao;
        this.tipoPosto = other.tipoPosto;
        this.pedido = other.pedido;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getPostoId() {
        return tipoPosto;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTipoPosto() {
        return this.tipoPosto;
    }

    public Ingrediente getIngrediente() {
        return this.ingrediente;
    }

    public Pedido getPedido() {
        return this.pedido;
    }

    public boolean isUltima() {
        return this.isUltima;
    }

    @Override
    public String toString() {
        return "Tarefa{" +
                "duracao=" + duracao +
                ", descricao='" + descricao + '\'' +
                ", tipoPosto='" + tipoPosto + '\'' +
                '}';
    }
}
