package dss.business.subUtilizadores;

import dss.business.SubAdministracao.Restaurante;

public class Gerente extends Utilizador {
    private String nome;
    private Restaurante restaurante;

    public Gerente(String nrUtilizador, String password, String nome) {
        super(nrUtilizador, password);
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public Restaurante getRestaurante(){
        return this.restaurante;
    }

    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }
}
