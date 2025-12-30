package dss.buisness.SubTarefa;

import dss.buisness.SubPedido.Ingrediente;
import dss.buisness.SubPedido.Produto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class tarefa {
    private int tempoExecMedio;
    private String descricao;
    private LocalDateTime horaInicio;
    private LocalDateTime horaFim;
    private String idPosto;
    private Boolean feita;
    private List<Ingrediente> ingredientes;
    private List<Produto> produtos;
    private List<tarefa> subTarefas;

    public tarefa() {
        this.ingredientes = new ArrayList<>();
        this.produtos = new ArrayList<>();
        this.subTarefas = new ArrayList<>();
    }

    public tarefa(int tempoExecMedio, String descricao, LocalDateTime horaInicio, LocalDateTime horaFim, String idPosto) {
        this();
        this.tempoExecMedio = tempoExecMedio;
        this.descricao = descricao;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
        this.idPosto = idPosto;
        this.feita = false;

    }

    public tarefa(tarefa other) {
        this.tempoExecMedio = other.tempoExecMedio;
        this.descricao = other.descricao;
        this.horaInicio = other.horaInicio;
        this.horaFim = other.horaFim;
        this.idPosto = other.idPosto;
        this.feita = other.feita;

        this.ingredientes = new ArrayList<>();
        if (other.ingredientes != null) {
            for (Ingrediente ing : other.ingredientes) {
                this.ingredientes.add(new Ingrediente(ing));
            }
        }

        this.produtos = new ArrayList<>();
        if (other.produtos != null) {
            for (Produto p : other.produtos) {
                Produto pCopy = new Produto();
                for (Ingrediente ing : p.getIngredientes()) {
                    pCopy.addIngrediente(new Ingrediente(ing));
                }
                this.produtos.add(pCopy);
            }
        }

        this.subTarefas = new ArrayList<>();
        if (other.subTarefas != null) {
            for (tarefa t : other.subTarefas) {
                this.subTarefas.add(new tarefa(t));
            }
        }
    }

    public int getTempoExecMedio() {
        return tempoExecMedio;
    }

    public void setTempoExecMedio(int tempoExecMedio) {
        this.tempoExecMedio = tempoExecMedio;
    }

    public String getIdPosto() {
        return idPosto;
    }

    public String getDescricao() {
        return descricao;
    }



    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalDateTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalDateTime getHoraFim() {
        return horaFim;
    }

    public void setHoraFim(LocalDateTime horaFim) {
        this.horaFim = horaFim;
    }

    public List<Ingrediente> getIngredientes() {
        return new ArrayList<>(ingredientes);
    }

    public void setIngredientes(List<Ingrediente> ingredientes) {
        this.ingredientes = ingredientes != null ? new ArrayList<>(ingredientes) : new ArrayList<>();
    }

    public void addIngrediente(Ingrediente ingrediente) {
        this.ingredientes.add(ingrediente);
    }

    public void removeIngrediente(Ingrediente ingrediente) {
        this.ingredientes.remove(ingrediente);
    }

    public List<Produto> getProdutos() {
        return new ArrayList<>(produtos);
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos != null ? new ArrayList<>(produtos) : new ArrayList<>();
    }

    public void addProduto(Produto produto) {
        this.produtos.add(produto);
    }

    public void removeProduto(Produto produto) {
        this.produtos.remove(produto);
    }

    public List<tarefa> getSubTarefas() {
        return new ArrayList<>(subTarefas);
    }

    public void setSubTarefas(List<tarefa> subTarefas) {
        this.subTarefas = subTarefas != null ? new ArrayList<>(subTarefas) : new ArrayList<>();
    }

    public void addSubTarefa(tarefa t) {
        this.subTarefas.add(t);
    }

    public void removeSubTarefa(tarefa t) {
        this.subTarefas.remove(t);
    }

    @Override
    public String toString() {
        return "tarefa{" +
                "tempoExecMedio=" + tempoExecMedio +
                ", descricao='" + descricao + '\'' +
                ", horaInicio=" + horaInicio +
                ", horaFim=" + horaFim +
                ", idPosto='" + idPosto + '\'' +
                ", ingredientes=" + ingredientes +
                ", produtos=" + produtos +
                ", subTarefasCount=" + (subTarefas != null ? subTarefas.size() : 0) +
                '}';
    }
}
