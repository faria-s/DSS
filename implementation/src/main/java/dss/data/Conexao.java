package dss.data;

import java.sql.*;

/**
 * Classe centralizada para gestão da conexão à base de dados MariaDB.
 */
public class Conexao {
  private static final String URL = "jdbc:mariadb://localhost:3306/dss_restaurante";
  private static final String USERNAME = "me";
  private static final String PASSWORD = "mypass";

  public static final Connection conexao = connect();

    private static Connection connect() {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            System.out.println("A conectar à base de dados...");
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (Exception e) {
            System.out.println("Falha na conexão: " + e.getMessage());
            System.exit(1);
            return null;
        }
    }
}
