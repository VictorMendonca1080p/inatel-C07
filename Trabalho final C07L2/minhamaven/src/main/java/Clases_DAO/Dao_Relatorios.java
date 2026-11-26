package Clases_DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Consultas com JOIN (somente leitura) usadas pelas opções de relação do menu.
public class Dao_Relatorios extends ConnectionDAO {

    // Transforma uma linha do ResultSet em texto para exibir
    private interface Linha {
        String montar(ResultSet rs) throws SQLException;
    }

    // 1:1  Supermercado <-> Dono
    public List<String> supermercadoComDono() {
        String sql = "SELECT Supermercado.nome AS NomeSupermercado, Dono.nome AS NomeDono "
                   + "FROM Supermercado "
                   + "INNER JOIN Dono ON Supermercado.dono_cpf = Dono.CPF";
        return executar(sql, rs -> rs.getString("NomeSupermercado") + " | " + rs.getString("NomeDono"));
    }

    // 1:N  Supermercado <-> Funcionario
    public List<String> supermercadoComFuncionarios() {
        String sql = "SELECT Supermercado.nome AS NomeSupermercado, "
                   + "Funcionario.nome AS NomeFuncionario, "
                   + "Funcionario.funcao AS FuncaoFuncionario "
                   + "FROM Supermercado "
                   + "INNER JOIN Funcionario ON Supermercado.funcionario_id = Funcionario.ID";
        return executar(sql, rs -> rs.getString("NomeSupermercado") + " | "
                + rs.getString("NomeFuncionario") + " | " + rs.getString("FuncaoFuncionario"));
    }

    // N:N  Produto <-> Supermercado, passando por Prateleiras
    public List<String> produtosPorSupermercado() {
        String sql = "SELECT Produto.nome AS NomeProduto, Supermercado.nome AS NomeSupermercado "
                   + "FROM Produto "
                   + "INNER JOIN Prateleiras ON Produto.idProduto = Prateleiras.produto_id "
                   + "INNER JOIN Supermercado ON Prateleiras.supermercado_cnpj = Supermercado.CNPJ";
        return executar(sql, rs -> rs.getString("NomeProduto") + " | " + rs.getString("NomeSupermercado"));
    }

    private List<String> executar(String sql, Linha formato) {
        List<String> linhas = new ArrayList<>();
        if (connectToDb() == null) return linhas;
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                linhas.add(formato.montar(rs));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao executar consulta: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return linhas;
    }

    //fechador de conexao
    private void fecharRecursos() {
        try {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
            if (st != null) st.close();
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.out.println("Erro ao fechar recursos: " + e.getMessage());
        }
        rs = null;
        pst = null;
        st = null;
        connection = null;
    }
}
