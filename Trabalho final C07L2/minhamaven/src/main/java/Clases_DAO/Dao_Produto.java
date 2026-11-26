package Clases_DAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Clases_modelo.Modelo_Produto;

public class Dao_Produto extends ConnectionDAO {

    //lista de validacao dos nomes das colunas
    private static final List<String> COLUNAS = List.of(
        "idProduto", 
        "nome", 
        "data_de_validade", 
        "marca_CNPJ", 
        "quantidade");

    public static boolean colunaValida(String coluna) {
        return COLUNAS.contains(coluna);
    }

    //INSERT
    public boolean INSERT(Modelo_Produto tabela) {
        if (connectToDb() == null) return false;
        String sql = "INSERT INTO Produto (idProduto, nome, data_de_validade, marca_CNPJ, quantidade) VALUES (?, ?, ?, ?, ?)";
        try {
            pst = connection.prepareStatement(sql);
            pst.setInt(1, tabela.get_idProduto());
            pst.setString(2, tabela.get_nome());
            pst.setString(3, tabela.get_data_de_validade());
            pst.setString(4, tabela.get_marca_CNPJ());
            pst.setInt(5, tabela.get_quantidade());
            pst.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir Produto: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    //SELECT geral
    public List<Modelo_Produto> SELECTgeral() {
        List<Modelo_Produto> lista = new ArrayList<>();
        if (connectToDb() == null) return lista;
        String sql = "SELECT * FROM Produto";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                lista.add(new Modelo_Produto(
                        rs.getInt("idProduto"),
                        rs.getString("nome"),
                        rs.getString("data_de_validade"),
                        rs.getString("marca_CNPJ"),
                        rs.getInt("quantidade")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar marca: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return lista;
    }

    //SELECT com filtro
    public List<Modelo_Produto> SELECTfiltro(String atributo, String filtro) {
        List<Modelo_Produto> marcas = new ArrayList<>();
        if (!colunaValida(atributo)) {
            System.out.println("Atributo inválido: " + atributo);
            return marcas;
        }
        if (connectToDb() == null) return marcas;
        String sql = "SELECT * FROM Produto WHERE " + atributo + " = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, filtro);
            rs = pst.executeQuery();
            while (rs.next()) {
                marcas.add(new Modelo_Produto(
                        rs.getInt("idProduto"),
                        rs.getString("nome"),
                        rs.getString("data_de_validade"),
                        rs.getString("marca_CNPJ"),
                        rs.getInt("quantidade")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar Produto: " + e.getMessage());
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
        String sql = "UPDATE Produto SET " + atributo1 + " = ? WHERE " + atributo2 + " = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, NewAtributo);
            pst.setString(2, filtro);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar Produto: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    //DELETE
    public boolean DELETE(int id) {
        if (connectToDb() == null) return false;
        String sql = "DELETE FROM Produto WHERE idProduto = ?";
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
