package Clases_DAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Clases_modelo.Modelo_Supermercado;

public class Dao_Supermercado extends ConnectionDAO {

    //lista de validacao dos nomes das colunas
    private static final List<String> COLUNAS = List.of(
        "CNPJ",
        "nome",
        "funcionario_id",
        "dono_CPF");

    public static boolean colunaValida(String coluna) {
        return COLUNAS.contains(coluna);
    }

    //INSERT
    public boolean INSERT(Modelo_Supermercado tabela) {
        if (connectToDb() == null) return false;
        String sql = "INSERT INTO Supermercado (CNPJ, nome, funcionario_id, dono_CPF) VALUES (?, ?, ?, ?)";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, tabela.get_CNPJ());
            pst.setString(2, tabela.get_nome());
            pst.setInt(3, tabela.get_funcionario_id());
            pst.setString(4, tabela.get_dono_CPF());
            pst.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir Supermercado: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    //SELECT geral
    public List<Modelo_Supermercado> SELECTgeral() {
        List<Modelo_Supermercado> lista = new ArrayList<>();
        if (connectToDb() == null) return lista;
        String sql = "SELECT * FROM Supermercado";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                lista.add(new Modelo_Supermercado(
                        rs.getString("CNPJ"),
                        rs.getString("nome"),
                        rs.getInt("funcionario_id"),
                        rs.getString("dono_CPF")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar Supermercados: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return lista;
    }

    //SELECT com filtro
    public List<Modelo_Supermercado> SELECTfiltro(String atributo, String filtro) {
        List<Modelo_Supermercado> lista = new ArrayList<>();
        if (!colunaValida(atributo)) {
            System.out.println("Atributo inválido: " + atributo);
            return lista;
        }
        if (connectToDb() == null) return lista;
        String sql = "SELECT * FROM Supermercado WHERE " + atributo + " = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, filtro);
            rs = pst.executeQuery();
            while (rs.next()) {
                lista.add(new Modelo_Supermercado(
                        rs.getString("CNPJ"),
                        rs.getString("nome"),
                        rs.getInt("funcionario_id"),
                        rs.getString("dono_CPF")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar Supermercados: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return lista;
    }

    //UPDATE
    public boolean UPDATE(String atributo1, String NewAtributo, String atributo2, String filtro) {
        if (!colunaValida(atributo1) || !colunaValida(atributo2)) {
            System.out.println("Atributo inválido.");
            return false;
        }
        if (connectToDb() == null) return false;
        String sql = "UPDATE Supermercado SET " + atributo1 + " = ? WHERE " + atributo2 + " = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, NewAtributo);
            pst.setString(2, filtro);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar Supermercado: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    //DELETE
    public boolean DELETE(String cnpj) {
        if (connectToDb() == null) return false;
        String sql = "DELETE FROM Supermercado WHERE CNPJ = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, cnpj);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao deletar Supermercado: " + e.getMessage());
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
