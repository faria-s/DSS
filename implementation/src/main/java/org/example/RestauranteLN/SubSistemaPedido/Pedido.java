package org.example.RestauranteLN.SubSistemaPedido;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<Menu> menus;
    private List<Produto> produtos;

    public Pedido() {
        this.menus = new ArrayList<Menu>();
        this.produtos = new ArrayList<Produto>();
    }

    public Pedido(List<Menu> menus, List<Produto> produtos) {
        this.menus = menus;
        this.produtos = produtos;
    }

    public void addMenu(Menu menu) {
        this.menus.add(menu);
    }

    public void addProduto(Produto produto) {
        this.produtos.add(produto);
    }

    public void removeMenu(Menu menu) {
        this.menus.remove(menu);
    }

    public void removeProduto(Produto produto) {
        this.produtos.remove(produto);
    }

    public List<Menu> getMenus() {
        return new ArrayList<>(this.menus);
    }

    public void setMenus(List<Menu> menus) {
        this.menus = menus;
    }

    public List<Produto> getProdutos() {
        return new ArrayList<>(this.produtos);
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }
}
