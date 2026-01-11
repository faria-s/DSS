package dss.business.subUtilizadores;

import dss.data.AdministradorDAO;
import dss.data.FuncionarioDAO;
import dss.data.GerenteDAO;

public class GesUtilizadoresFacade implements IGesUtilizadores {
    private FuncionarioDAO funcionariosDAO;
    private GerenteDAO gerentesDAO;
    private AdministradorDAO adminDAO;

    public GesUtilizadoresFacade() {
        this.funcionariosDAO = new FuncionarioDAO();
        this.gerentesDAO = new GerenteDAO();
        this.adminDAO = new AdministradorDAO();
    }

    @Override
    public boolean authFuncionario(String nr, String pass) {
        try {
            return this.funcionariosDAO.containsKey(nr, pass);
        } catch (Exception e) {
            throw new RuntimeException("Error auth funcionario", e);
        }
    }

    @Override
    public boolean authGerente(String nr, String pass) {
        try {
            return this.gerentesDAO.containsKey(nr, pass);
        } catch (Exception e) {
            throw new RuntimeException("Error auth funcionario", e);
        }
    }

    @Override
    public boolean authAdmin(String nr, String pass) {
        try {
            return this.adminDAO.containsKey(nr, pass);
        } catch (Exception e) {
            throw new RuntimeException("Error auth funcionario", e);
        }
    }

    @Override
    public int getPostoFuncionario(String nr) {
        try {
            return this.funcionariosDAO.get(nr).getPosto();
        } catch (Exception e) {
            throw new RuntimeException("Error get posto funcionario", e);
        }
    }

    @Override
    public int getRestauranteGerente(String nr) {
        try {
            return this.gerentesDAO.get(nr).getRestaurante().getId();
        } catch (Exception e) {
            throw new RuntimeException("Error get posto funcionario", e);
        }
    }

    @Override
    public String getAdminName(String nr) {
        try {
            return this.adminDAO.get(nr).getNome();
        } catch (Exception e) {
            throw new RuntimeException("Error get posto funcionario", e);
        }
    }
}
