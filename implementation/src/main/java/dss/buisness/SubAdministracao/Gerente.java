package dss.buisness.SubAdministracao;

public class Gerente {
    private String nome;
    private String password;

    public Gerente(String nome, String password) {
        this.nome = nome;
        this.password = password;
    }

    public String getNome() {
        return nome;
    }

    public boolean autenticaGerente(String nome, String password) {
        return this.nome.equals(nome) && this.password.equals(password);
    }
}
