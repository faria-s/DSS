package dss.business.subUtilizadores;

public interface IGesUtilizadores {

    boolean authFuncionario(String nr, String pass);
    boolean authGerente(String nr, String pass);
    boolean authAdmin(String nr, String pass);

    int getPostoFuncionario(String nr);
    int getRestauranteGerente(String nr);

    String getAdminName(String nr);
}
