package dss.buisness.SubAdministracao;

public class Administrador {
        private String nome;
        private String password;


        public Administrador(String nome, String password) {
            this.nome = nome;
            this.password = password;
        }

        public String getNome() {
            return nome;
        }

        public boolean autenticaAdministrador(String nome, String password) {
            return this.nome.equals(nome) && this.password.equals(password);
        }
}
