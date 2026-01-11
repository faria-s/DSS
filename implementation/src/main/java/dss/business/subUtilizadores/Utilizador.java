package dss.business.subUtilizadores;

public abstract class Utilizador {
    String nrUtilizador;
    String password;
    String nome;

    Utilizador(String nrUtilizador, String password, String nome) {
        this.nrUtilizador = nrUtilizador;
        this.password = password;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
