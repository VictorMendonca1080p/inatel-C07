package Clases_DAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Clases_modelo.Modelo_Funcionario;

public class Dao_Funcionario extends ConnectionDAO {

    //lista de validacao dos nomes das colunas
    private static final List<String> COLUNAS = List.of(
        "ID", 
        "nome", 
        "funcao", 
        "salario");

    public static boolean colunaValida(String coluna) {
        return COLUNAS.contains(coluna);
    }

    //INSERT
    public boolean INSERT(Modelo_Funcionario tabela) {
        if (connectToDb() == null) return false;
        String sql = "INSERT INTO Funcionario (ID, nome, funcao, salario) VALUES (?, ?, ?, ?)";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, tabela.get_ID());
            pst.setString(2, tabela.get_nome());
            pst.setString(3, tabela.get_funcao());
            pst.setFloat(4, tabela.get_salario());
            pst.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir Funcionario: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    //SELECT geral
    public List<Modelo_Funcionario> SELECTgeral() {
        List<Modelo_Funcionario> lista = new ArrayList<>();
        if (connectToDb() == null) return lista;
        String sql = "SELECT * FROM Funcionario";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                lista.add(new Modelo_Funcionario(
                        rs.getInt("ID"),
                        rs.getString("nome"),
                        rs.getString("funcao"),
                        rs.getFloat("salario")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar Funcionarios: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return lista;
    }

    //SELECT com filtro
    public List<Modelo_Funcionario> SELECTfiltro(String atributo, String filtro) {
        List<Modelo_Funcionario> marcas = new ArrayList<>();
        if (!colunaValida(atributo)) {
            System.out.println("Atributo inválido: " + atributo);
            return marcas;
        }
        if (connectToDb() == null) return marcas;
        String sql = "SELECT * FROM Funcionario WHERE " + atributo + " = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, filtro);
            rs = pst.executeQuery();
            while (rs.next()) {
                marcas.add(new Modelo_Funcionario(
                        rs.getInt("ID"),
                        rs.getString("nome"),
                        rs.getString("funcao"),
                        rs.getFloat("salario")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar Funcionarios: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return marcas;
    }

    //UPDATE
    public boolean UPDATE(String atributo1, String NewAtributo, String atributo2, String filtro) {
        if (!colunaValida(atributo1) || !colunaValida(atributo2)) {
            System.out.println("Atributo inválido.");
            return false;
        }
        if (connectToDb() == null) return false;
        String sql = "UPDATE Funcionario SET " + atributo1 + " = ? WHERE " + atributo2 + " = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, NewAtributo);
            pst.setString(2, filtro);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar Funcionario: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    //DELETE
    public boolean DELETE(int id) {
        if (connectToDb() == null) return false;
        String sql = "DELETE FROM Funcionario WHERE idProduto = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao deletar Produto: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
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
