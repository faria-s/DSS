package dss.business.subUtilizadores;

public class Funcionario extends Utilizador {
    private String nome;
    private int idPosto;

    public Funcionario(String nrUtilizador, String password, String nome, int idPosto) {
        super(nrUtilizador, password);
        this.nome = nome;
        this.idPosto = idPosto;
    }

    public String getNrUtilizador() {
        return nrUtilizador;
    }

    public String getPassword() {
        return password;
    }
    public String getNome() {
        return nome;
    }

    public int getPosto() {
        return idPosto;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPosto(int idPosto) {
        this.idPosto = idPosto;
    }

    @Override
    public String toString() {
        return "Funcionario{" + "nrUtilizador='" + nrUtilizador + '\'' + ", nome='" + nome + '\'' + '}';
    }
}
