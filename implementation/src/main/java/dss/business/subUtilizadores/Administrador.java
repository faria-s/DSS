package dss.business.subUtilizadores;

public class Administrador extends Utilizador{
        private String nome;


        public Administrador(String nrUtilizador, String password, String nome) {
            super(nrUtilizador, password);
            this.nome = nome;
        }

        public String getNome() {
            return nome;
        }

}
