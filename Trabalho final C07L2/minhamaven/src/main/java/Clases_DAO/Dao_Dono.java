package Clases_DAO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Clases_modelo.Modelo_Dono;

public class Dao_Dono extends ConnectionDAO {

    //lista de validacao dos nomes das colunas
    private static final List<String> COLUNAS = List.of(
        "CPF",
        "nome");

    public static boolean colunaValida(String coluna) {
        return COLUNAS.contains(coluna);
    }

    //INSERT
    public boolean INSERT(Modelo_Dono tabela) {
        if (connectToDb() == null) return false;
        String sql = "INSERT INTO Dono (CPF, nome) VALUES (?, ?)";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, tabela.get_CPF());
            pst.setString(2, tabela.get_nome());
            pst.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir Dono: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    //SELECT geral
    public List<Modelo_Dono> SELECTgeral() {
        List<Modelo_Dono> lista = new ArrayList<>();
        if (connectToDb() == null) return lista;
        String sql = "SELECT * FROM Dono";
        try {
            st = connection.createStatement();
            rs = st.executeQuery(sql);
            while (rs.next()) {
                lista.add(new Modelo_Dono(
                        rs.getString("CPF"),
                        rs.getString("nome")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar Donos: " + e.getMessage());
        } finally {
            fecharRecursos();
        }
        return lista;
    }

    //SELECT com filtro
    public List<Modelo_Dono> SELECTfiltro(String atributo, String filtro) {
        List<Modelo_Dono> lista = new ArrayList<>();
        if (!colunaValida(atributo)) {
            System.out.println("Atributo inválido: " + atributo);
            return lista;
        }
        if (connectToDb() == null) return lista;
        String sql = "SELECT * FROM Dono WHERE " + atributo + " = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, filtro);
            rs = pst.executeQuery();
            while (rs.next()) {
                lista.add(new Modelo_Dono(
                        rs.getString("CPF"),
                        rs.getString("nome")));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar Donos: " + e.getMessage());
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
        String sql = "UPDATE Dono SET " + atributo1 + " = ? WHERE " + atributo2 + " = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, NewAtributo);
            pst.setString(2, filtro);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar Dono: " + e.getMessage());
            return false;
        } finally {
            fecharRecursos();
        }
    }

    //DELETE
    public boolean DELETE(String cpf) {
        if (connectToDb() == null) return false;
        String sql = "DELETE FROM Dono WHERE CPF = ?";
        try {
            pst = connection.prepareStatement(sql);
            pst.setString(1, cpf);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao deletar Dono: " + e.getMessage());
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
