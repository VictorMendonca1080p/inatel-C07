package Clases_DAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Clases_modelo.Modelo_Marca;

public class Dao_Marca extends ConnectionDAO {
    
    //lista de validacao dos nomes das colunas
    private static final List<String> COLUNAS = List.of("CNPJ", "nome", "data_de_fundacao");

    public static boolean colunaValida(String coluna) {
        return COLUNAS.contains(coluna);
    }

    //INSERT
    public boolean INSERT(Modelo_Marca tabela) {
        if (connectToDb() == null) return false;
        String sql = "INSERT INTO Marca (CNPJ, nome, data_de_fundacao) VALUES (?, ?, ?)";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, tabela.getCNPJ());
            pst.setString(2, tabela.getnome());
            pst.setString(3, tabela.getdta_de_fundacao());
            pst.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir marca: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    //SELECT geral
    public List<Modelo_Marca> SELECTgeral() {
        List<Modelo_Marca> marcas = new ArrayList<>();
        if (connectToDb() == null) return marcas;
        String sql = "SELECT * FROM Marca";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                marcas.add(new Modelo_Marca(
                        rs.getString("CNPJ"),
                        rs.getString("nome"),
                        rs.getString("data_de_fundacao")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar marca: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return marcas;
    }

    //SELECT com filtro
    public List<Modelo_Marca> SELECTfiltro(String atributo, String filtro) {
        List<Modelo_Marca> marcas = new ArrayList<>();
        if (!colunaValida(atributo)) {
            System.out.println("Atributo inválido: " + atributo);
            return marcas;
        }
        if (connectToDb() == null) return marcas;
        String sql = "SELECT * FROM Marca WHERE " + atributo + " = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, filtro);
            rs = pst.executeQuery();
            while (rs.next()) {
                marcas.add(new Modelo_Marca(
                        rs.getString("CNPJ"),
                        rs.getString("nome"),
                        rs.getString("data_de_fundacao")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar marca: " + e.getMessage());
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
        String sql = "UPDATE Marca SET " + atributo1 + " = ? WHERE " + atributo2 + " = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, NewAtributo);
            pst.setString(2, filtro);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar marca: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    //DELETE
    public boolean DELETE(String id) {
        if (connectToDb() == null) return false;
        String sql = "DELETE FROM Marca WHERE CNPJ = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao deletar marca: " + e.getMessage());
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
