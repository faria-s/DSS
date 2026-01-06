package dss.business.SubAdministracao;

import dss.business.SubPedido.Pedido;
import dss.business.SubTarefa.Posto;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Restaurante {
    private int id;
    private String nome;

    private List<Pedido> pedidos;
    private List<Posto> postos;
    private Map<String, Integer> stock;


    public Restaurante(String nome, int id) {
            this.nome = nome;
            this.id = id;
            this.pedidos = new ArrayList<>();  // ⚡ inicializar
            this.postos = new ArrayList<>();
            this.stock = new HashMap<>();
    }


    public int getId(){return id;}
    public String getNome() {
        return nome;
    }

    public float getFaturacao() {
        if (pedidos == null || pedidos.isEmpty()) return 0f;
        float sum = 0f;
        for (Pedido pedido : pedidos) {
            sum += pedido.calcularTotal();
        }
        return sum;
    }

    public Duration getMediaPedido() {
        if (pedidos.isEmpty()) {
            return Duration.ZERO;
        }

        long totalSegundos = 0;
        int nr = 0;

        for (Pedido pedido : pedidos) {
            Duration d = pedido.getTempoPedido();
            if (d != null) {
                totalSegundos += d.getSeconds();
                nr++;
            }
        }

        if (nr == 0) {
            return Duration.ZERO;
        }

        return Duration.ofSeconds(totalSegundos / nr);
    }

    public List<Pedido> getPedidos(){
        return this.pedidos;
    }

    public void addPedido(Pedido pedido){
        this.pedidos.add(pedido);
    }

    public void addPosto(Posto posto){
        this.postos.add(posto);
    }

    public List<Posto> getPostos(){
        return this.postos;
    }

    public Map<String, Integer> getStock(){
        return this.stock;
    }
}
