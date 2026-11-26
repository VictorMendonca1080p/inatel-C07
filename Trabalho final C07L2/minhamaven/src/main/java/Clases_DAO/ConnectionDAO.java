package Clases_DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public abstract class ConnectionDAO {

    Connection connection;        // Conexão com o banco
    PreparedStatement pst;        // Comando SQL com parâmetros (?)
    Statement st;                 // Comando SQL simples (sem parâmetros)
    ResultSet rs;                 // Resultado das consultas (SELECT)

    // Dados de acesso: ajuste para o seu MySQL (ou use variáveis de ambiente).
    String host = env("DB_HOST", "localhost");
    String port = env("DB_PORT", "3306");
    String database = env("DB_NAME", "entregaFinal"); // <-- TROQUE PELO NOME REAL DO BANCO
    String user = env("DB_USER", "root");
    String password = env("DB_PASSWORD", "root");           // <-- TROQUE PELA SUA SENHA
    String url = "jdbc:mysql://" + host + ":" + port + "/" + database
            + "?useSSL=false&allowPublicKeyRetrieval=true";

    // Abre a conexão com o banco
    public Connection connectToDb() {
        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            connection = null;
            System.out.println("Erro ao conectar com o banco de dados: " + e.getMessage());
            System.out.println("  URL usada: " + url + " | usuário: " + user);
        }
        return connection;
    }

    private static String env(String nome, String padrao) {
        String valor = System.getenv(nome);
        return valor != null ? valor : padrao;
    }
}
