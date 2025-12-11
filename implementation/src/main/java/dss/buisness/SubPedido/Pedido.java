package dss.buisness.SubPedido;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int id;
    private List<Menu> menus;
    private List<Produto> produtos;
    private String nota;

    public Pedido(int id) {
        this.id=id;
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

    public Boolean addProduto(Produto produto) {
        this.produtos.add(produto);
        return true;
    }

    public Boolean setNota(String nota) {
        this.nota = nota;
        return true;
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

    public int ValorTotal() {
        int total = 0;
        for (Menu menu : this.menus) {
            total += menu.getPreco();
        }
        for (Produto produto : this.produtos) {
            total += produto.getPreco();
        }
        return total;
    }

    public void retiraProdutoPorAlergenio(Produto produto, String alergenio) {
        for (Ingrediente ingrediente : produto.getIngredientes()) {
            if (ingrediente.contemAlergenico(alergenio)) {
                this.produtos.remove(produto);
            }
        }
    }

    public void retiraMenuPorAlergenio(Menu menu, String alergenio) {
        for (Produto produto : menu.getComponentes()) {
            for (Ingrediente ingrediente : produto.getIngredientes()) {
                if (ingrediente.contemAlergenico(alergenio)) {
                    this.menus.remove(menu);
                }
            }
        }
    }
}
