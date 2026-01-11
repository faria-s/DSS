package dss.business.SubTarefa;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class Posto {
    private int id;
    private String descricao;
    private Map<String, Integer> stock; // key: nomeIngrediente , value: numeroStock

    private Queue<Tarefa> aFazer = new LinkedList<>();
    private Queue<Tarefa> emEspera = new LinkedList<>();
    private Tarefa aRealizar;

    public Posto(String descricao, int idPosto) {
        this.id = idPosto;
        this.descricao = descricao;
        this.aFazer = new ArrayDeque<Tarefa>();
        this.emEspera = new ArrayDeque<Tarefa>();
        this.aRealizar = null;
        this.stock = new java.util.HashMap<>();
    }

    public Map<String, Integer> getStock() {
        return stock;
    }

    public void setStock(Map<String, Integer> stock) {
        this.stock = stock != null ? stock : new java.util.HashMap<>();
    }

    public int getId() {
        return this.id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String popTarefa() {
        try {
            this.aRealizar = aFazer.poll();
            return this.aRealizar.getDescricao();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao começar Tarefa: ", e);
        }
    }

    public boolean hasTarefas() {
        return !aFazer.isEmpty();
    }

    public void addTarefa(Tarefa t) {
        aFazer.add(t);
    }

    public void adiarTarefa() {
        this.emEspera.add(aRealizar);
        aRealizar = null;
    }

    /*
     * ======================
     * Queue setters
     * ======================
     */

    public void setAFazer(Queue<Tarefa> aFazer) {
        if (aFazer == null) {
            this.aFazer = new LinkedList<>();
        } else {
            this.aFazer = new LinkedList<>(aFazer);
        }
    }

    public void setEmEspera(Queue<Tarefa> emEspera) {
        if (emEspera == null) {
            this.emEspera = new LinkedList<>();
        } else {
            this.emEspera = new LinkedList<>(emEspera);
        }
    }

    public void setARealizar(Tarefa aRealizar) {
        this.aRealizar = aRealizar;
    }

    /*
     * ======================
     * Getters
     * ======================
     */

    public Queue<Tarefa> getAFazer() {
        return new LinkedList<>(aFazer);
    }

    public Queue<Tarefa> getEmEspera() {
        return new LinkedList<>(emEspera);
    }

    public Tarefa getARealizar() {
        return aRealizar;
    }

    @Override
    public String toString() {
        return "Posto{" +
                "descricao='" + descricao + '\'' +
                '}';
    }
}
