package dss.buisness.SubPedido;


public class Menu {
    private Produto pratoPrincipal;
    private Produto acompanhamento;
    private Produto bebida;

    public Menu(Produto pratoPrincipal, Produto batatas, Produto bebida) {
        this.pratoPrincipal = new Produto(pratoPrincipal.getIngredientes());
        this.acompanhamento = new Produto(batatas.getIngredientes());
        this.bebida = new Produto(bebida.getIngredientes());
    }

    public Produto getPratoPrincipal() {
        return this.pratoPrincipal;
    }

    public void setPratoPrincipal(Produto pratoPrincipal) {
        this.pratoPrincipal = pratoPrincipal;
    }

    public Produto getAcompanhamento() {
        return this.acompanhamento;
    }

    public void setAcompanhamento(Produto acompanhamento) {
        this.acompanhamento = acompanhamento;
    }

    public Produto getBebida() {
        return this.bebida;
    }

    public void setBebida(Produto bebida) {
        this.bebida = bebida;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // same reference
        if (obj == null || getClass() != obj.getClass()) return false; // null or different class

        Menu other = (Menu) obj;

        if (pratoPrincipal != null ? !pratoPrincipal.equals(other.pratoPrincipal) : other.pratoPrincipal != null)
            return false;

        if (acompanhamento != null ? !acompanhamento.equals(other.acompanhamento) : other.acompanhamento != null) return false;

        return bebida != null ? bebida.equals(other.bebida) : other.bebida == null;
    }
}
