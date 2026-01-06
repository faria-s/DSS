package dss.business.SubPedido;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Pedido {
    int id;
    private List<Menu> menus = new ArrayList<Menu> ();
    private List<Produto> produtos = new ArrayList<Produto>();
    private String nota = "";
    private String entrega = "Balcão";
    private LocalDateTime horaInicio = null;
    private LocalDateTime horaFim = null;

    public Pedido(int id) {
        this.id= id;
    }

    public Pedido(int id, String nota, String entrega, LocalDateTime horaInicio, LocalDateTime horaFim){
        this.id = id;
        this.nota = nota;
        this.entrega = entrega;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
    }


    public int criaAdicionaMenu(){
        Menu menu = new Menu();

        this.menus.add(menu);

        return menus.size() - 1;
    }

    public void addPratoPrincipal(int idMenu, Produto produto){
        if (idMenu < 0 || idMenu >= menus.size()) {
            throw new IllegalArgumentException("ID do menu inválido: " + idMenu + ", menus existentes: " + menus.size());
        }
        if (produto.getIngredientes().isEmpty()) {
            throw new IllegalArgumentException("Produto sem ingredientes");
        }

        try {
            this.menus.get(idMenu).setPratoPrincipal(produto);
        } catch (Exception e) {
            throw new RuntimeException("Falha adicionar pratoPrincipal ao Menu:", e);
        }
    }

    public void addAcompanhamento(int idMenu, Produto produto){
        try{
            this.menus.get(idMenu).setAcompanhamento(produto);
        } catch (Exception e){
            throw new RuntimeException ("Falha adicionar acompanhamento ao Menu:", e);
        }
    }

    public void addBebida(int idMenu, Produto produto){
        try{
            this.menus.get(idMenu).setBebida(produto);
        } catch (Exception e){
            throw new RuntimeException ("Falha adicionar bebida ao Menu:", e);
        }
    }

    public int addMenu(Menu menu) {
        this.menus.add(menu);
        return this.menus.size();
    }

    public int addProduto(Produto produto) {
        this.produtos.add(produto);
        return this.produtos.size();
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

    public int getId(){
        return this.id;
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

    public float calcularTotal() {
        float total = 0;

        for (Produto p : produtos) {
            total += p.getPreco();
        }

        for (Menu m : menus) {
            total += m.getPreco();
        }

        return total;
    }

    public void setEntrega(String entrega){
        this.entrega = entrega;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (Menu menu : menus) {
            sb.append("Menu ")
                    .append(menu.getPratoPrincipal().getNome())
                    .append(":\n");

            if (menu.getPratoPrincipal() != null) {
                sb.append("\t")
                        .append(menu.getPratoPrincipal().getNome())
                        .append("\n");
            }

            if (menu.getAcompanhamento() != null) {
                sb.append("\t")
                        .append(menu.getAcompanhamento().getNome())
                        .append("\n");
            }

            if (menu.getBebida() != null) {
                sb.append("\t")
                        .append(menu.getBebida().getNome())
                        .append("\n");
            }

            sb.append("\n");
        }

        for (Produto produto : produtos) {
            sb.append(produto.getNome())
                    .append("\n\n");
        }

        if (!Objects.equals(this.nota, "")){
            sb.append("Nota: ").append(this.nota).append("\n\n");
        }

        sb.append("Método Entrega: ").append(this.entrega);
        sb.append("\nTempo Espera: ").append("4 min");

        return sb.toString();
    }

    public List<Ingrediente> getIngredientes() {
        List<Ingrediente> res = new ArrayList<>();

        if (produtos != null) {
            for (Produto p : produtos) {
                if (p.getIngredientes() != null) {
                    res.addAll(p.getIngredientes());
                }
            }
        }

        if (menus != null) {
            for (Menu m : menus) {
                Produto[] produtosMenu = { m.getPratoPrincipal(), m.getAcompanhamento(), m.getBebida() };
                for (Produto p : produtosMenu) {
                    if (p != null && p.getIngredientes() != null) {
                        res.addAll(p.getIngredientes());
                    }
                }
            }
        }

        return res;
    }

    public String getNota() {
        return nota;
    }


    public String getEntrega() {
        return entrega;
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


    public Duration getTempoPedido() {
        if (horaInicio == null || horaFim == null) {
            return null; // ou Duration.ZERO, dependendo do que você prefere
        }
        return Duration.between(horaInicio, horaFim);
    }


}
